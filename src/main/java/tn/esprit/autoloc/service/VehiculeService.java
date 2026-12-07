package tn.esprit.autoloc.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.Equipement;
import tn.esprit.autoloc.domain.StatutVehicule;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.dto.StatistiqueDTO;
import tn.esprit.autoloc.dto.VehiculeDTO;
import tn.esprit.autoloc.dto.VehiculeRequestDTO;
import tn.esprit.autoloc.mapper.VehiculeMapper;
import tn.esprit.autoloc.repository.AgenceRepository;
import tn.esprit.autoloc.repository.EquipementRepository;
import tn.esprit.autoloc.repository.VehiculeRepository;
import tn.esprit.autoloc.service.tarification.TarificationService;
import tn.esprit.autoloc.service.validation.VehiculeValidator;
import tn.esprit.autoloc.web.exception.ResourceNotFoundException;

import java.math.BigDecimal;
import java.util.List;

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

    // =====================================================================
    // Atelier Keywords (méthodes dérivées du repository)
    // =====================================================================

    /** 1. Véhicules d'une marque précise. */
    @Transactional(readOnly = true)
    public List<VehiculeDTO> rechercherParMarque(String marque) {
        return mapper.toDtoList(vehiculeRepository.findByMarque(marque));
    }

    /** 2. Véhicules d'une catégorie donnée. */
    @Transactional(readOnly = true)
    public List<VehiculeDTO> rechercherParCategorie(CategorieVehicule categorie) {
        return mapper.toDtoList(vehiculeRepository.findByCategorie(categorie));
    }

    /** 3. Véhicules d'un statut donné (DISPONIBLE par défaut côté contrôleur). */
    @Transactional(readOnly = true)
    public List<VehiculeDTO> rechercherParStatut(StatutVehicule statut) {
        return mapper.toDtoList(vehiculeRepository.findByStatut(statut));
    }

    /** 5. Marque contenant une chaîne. */
    @Transactional(readOnly = true)
    public List<VehiculeDTO> rechercherMarqueContenant(String chaine) {
        return mapper.toDtoList(vehiculeRepository.findByMarqueContainingIgnoreCase(chaine));
    }

    /** 6. Modèle commençant par une chaîne. */
    @Transactional(readOnly = true)
    public List<VehiculeDTO> rechercherModeleCommencantPar(String prefixe) {
        return mapper.toDtoList(vehiculeRepository.findByModeleStartingWithIgnoreCase(prefixe));
    }

    /** 8. Tarif strictement supérieur au seuil. */
    @Transactional(readOnly = true)
    public List<VehiculeDTO> rechercherTarifSuperieur(BigDecimal seuil) {
        return mapper.toDtoList(vehiculeRepository.findByTarifJournalierGreaterThan(seuil));
    }

    /** 9. Tarif strictement inférieur au seuil. */
    @Transactional(readOnly = true)
    public List<VehiculeDTO> rechercherTarifInferieur(BigDecimal seuil) {
        return mapper.toDtoList(vehiculeRepository.findByTarifJournalierLessThan(seuil));
    }

    /** 10. Tarif supérieur ou égal au seuil. */
    @Transactional(readOnly = true)
    public List<VehiculeDTO> rechercherTarifSuperieurOuEgal(BigDecimal seuil) {
        return mapper.toDtoList(vehiculeRepository.findByTarifJournalierGreaterThanEqual(seuil));
    }

    /** 11. Marque donnée ET statut DISPONIBLE. */
    @Transactional(readOnly = true)
    public List<VehiculeDTO> rechercherMarqueDisponible(String marque) {
        return mapper.toDtoList(vehiculeRepository.findByMarqueAndStatut(marque, StatutVehicule.DISPONIBLE));
    }

    /** 12. Catégorie 1 OU catégorie 2 (SUV ou BERLINE par défaut côté contrôleur). */
    @Transactional(readOnly = true)
    public List<VehiculeDTO> rechercherDeuxCategories(CategorieVehicule c1, CategorieVehicule c2) {
        return mapper.toDtoList(vehiculeRepository.findByCategorieOrCategorie(c1, c2));
    }

    /** 13. Marque donnée ET tarif inférieur au seuil. */
    @Transactional(readOnly = true)
    public List<VehiculeDTO> rechercherMarqueTarifInferieur(String marque, BigDecimal seuil) {
        return mapper.toDtoList(vehiculeRepository.findByMarqueAndTarifJournalierLessThan(marque, seuil));
    }

    /** 17. Véhicules disponibles triés par tarif croissant. */
    @Transactional(readOnly = true)
    public List<VehiculeDTO> disponiblesParTarifCroissant() {
        return mapper.toDtoList(
                vehiculeRepository.findByStatutOrderByTarifJournalierAsc(StatutVehicule.DISPONIBLE));
    }

    /** 18. Tous les véhicules triés par tarif décroissant. */
    @Transactional(readOnly = true)
    public List<VehiculeDTO> tousParTarifDecroissant() {
        return mapper.toDtoList(vehiculeRepository.findAllByOrderByTarifJournalierDesc());
    }

    // =====================================================================
    // Atelier JPQL
    // =====================================================================

    /** Véhicules d'une agence (404 si l'agence n'existe pas). */
    @Transactional(readOnly = true)
    public List<VehiculeDTO> getVehiculesByAgence(Long idAgence) {
        charger(agenceRepository, idAgence, "Agence");
        return mapper.toDtoList(vehiculeRepository.getVehiculesByAgence(idAgence));
    }

    /** Nombre de véhicules par agence : conversion des Object[] en StatistiqueDTO. */
    @Transactional(readOnly = true)
    public List<StatistiqueDTO> countVehiculesByAgence() {
        return vehiculeRepository.countVehiculesByAgence().stream()
                .map(ligne -> new StatistiqueDTO(
                        (Long) ligne[0],
                        (String) ligne[1],
                        ((Number) ligne[2]).longValue()))
                .toList();
    }
}
