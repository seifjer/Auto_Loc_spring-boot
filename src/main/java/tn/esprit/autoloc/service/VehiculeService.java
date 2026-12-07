package tn.esprit.autoloc.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.domain.Equipement;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.dto.VehiculeDTO;
import tn.esprit.autoloc.dto.VehiculeRequestDTO;
import tn.esprit.autoloc.mapper.VehiculeMapper;
import tn.esprit.autoloc.repository.AgenceRepository;
import tn.esprit.autoloc.repository.EquipementRepository;
import tn.esprit.autoloc.repository.VehiculeRepository;
import tn.esprit.autoloc.service.tarification.TarificationService;
import tn.esprit.autoloc.service.validation.VehiculeValidator;
import tn.esprit.autoloc.web.exception.ResourceNotFoundException;

/**
 * SRP : gère uniquement les opérations métier sur les véhicules.
 * La validation est déléguée à VehiculeValidator, la journalisation à JournalisationService,
 * la conversion entité <-> DTO à VehiculeMapper (MapStruct).
 * DIP/DI : toutes les dépendances sont injectées par le constructeur.
 */
@Service
public class VehiculeService extends AbstractCrudService<Vehicule, VehiculeDTO, VehiculeRequestDTO> {

    private final VehiculeValidator validator;
    private final JournalisationService journal;
    private final VehiculeRepository vehiculeRepository;
    private final AgenceRepository agenceRepository;
    private final EquipementRepository equipementRepository;
    private final TarificationService tarificationService;

    public VehiculeService(VehiculeRepository repository,
                           VehiculeMapper mapper,
                           VehiculeValidator validator,
                           JournalisationService journal,
                           AgenceRepository agenceRepository,
                           EquipementRepository equipementRepository,
                           TarificationService tarificationService) {
        super(repository, mapper, "Vehicule");
        this.vehiculeRepository = repository;
        this.validator = validator;
        this.journal = journal;
        this.agenceRepository = agenceRepository;
        this.equipementRepository = equipementRepository;
        this.tarificationService = tarificationService;
    }

    /** idAgence est facultatif : s'il est fourni, l'agence est rattachée. */
    @Override
    protected void completerEntite(VehiculeRequestDTO request, Vehicule vehicule) {
        if (request.getIdAgence() != null) {
            vehicule.setAgence(charger(agenceRepository, request.getIdAgence(), "Agence"));
        }
    }

    /** Équivalent refactorisé de ajouter() : validation + journalisation avant enregistrement. */
    @Override
    protected void avantEnregistrement(Vehicule vehicule) {
        validator.validerPourAjout(vehicule);
        journal.info("Enregistrement du véhicule {}", vehicule.getImmatriculation());
    }

    /** Calcul du prix d'une location (Strategy) à partir de l'identifiant du véhicule. */
    @Transactional(readOnly = true)
    public double calculerTarif(Long idVehicule, String type, int jours) {
        return tarificationService.calculer(type, findEntityById(idVehicule), jours);
    }

    // ---------- @ManyToOne : Vehicule -> Agence ----------

    private Vehicule chargerVehicule(Long idVehicule) {
        return vehiculeRepository.findDetailsById(idVehicule)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Vehicule introuvable avec l'identifiant " + idVehicule));
    }

    @Transactional
    public VehiculeDTO affecterVehicule(Long idVehicule, Long idAgence) {
        Vehicule vehicule = chargerVehicule(idVehicule);
        Agence agence = charger(agenceRepository, idAgence, "Agence");
        vehicule.setAgence(agence);
        return mapper.toDto(vehiculeRepository.save(vehicule));
    }

    // ---------- @ManyToMany : Vehicule <-> Equipement ----------

    @Transactional
    public VehiculeDTO affecterEquipement(Long idVehicule, Long idEquipement) {
        Vehicule vehicule = chargerVehicule(idVehicule);
        Equipement equipement = charger(equipementRepository, idEquipement, "Equipement");
        vehicule.getEquipements().add(equipement);
        return mapper.toDto(vehiculeRepository.save(vehicule));
    }

    @Transactional
    public VehiculeDTO desaffecterEquipement(Long idVehicule, Long idEquipement) {
        Vehicule vehicule = chargerVehicule(idVehicule);
        boolean retire = vehicule.getEquipements()
                .removeIf(e -> e.getIdEquipement().equals(idEquipement));
        if (!retire) {
            throw new IllegalArgumentException(
                    "L'équipement " + idEquipement + " n'est pas installé sur ce véhicule");
        }
        return mapper.toDto(vehiculeRepository.save(vehicule));
    }
}
