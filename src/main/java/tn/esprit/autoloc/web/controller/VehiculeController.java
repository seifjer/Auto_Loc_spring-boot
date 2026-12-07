package tn.esprit.autoloc.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.StatutVehicule;
import tn.esprit.autoloc.dto.StatistiqueDTO;
import tn.esprit.autoloc.dto.VehiculeDTO;
import tn.esprit.autoloc.dto.VehiculeRequestDTO;
import tn.esprit.autoloc.service.VehiculeService;

import java.math.BigDecimal;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/vehicules")
@Tag(name = "Vehicules")
public class VehiculeController extends AbstractCrudController<VehiculeDTO, VehiculeRequestDTO> {

    private final VehiculeService vehiculeService;

    public VehiculeController(VehiculeService service) {
        super(service);
        this.vehiculeService = service;
    }

    /** Ex : GET /api/vehicules/1/tarif?type=weekend&jours=3 */
    @GetMapping("/{id}/tarif")
    public Map<String, Object> calculerTarif(@PathVariable Long id,
                                             @RequestParam(defaultValue = "standard") String type,
                                             @RequestParam int jours) {
        Map<String, Object> body = new LinkedHashMap<>();
        body.put("idVehicule", id);
        body.put("type", type);
        body.put("jours", jours);
        body.put("prix", vehiculeService.calculerTarif(id, type, jours));
        return body;
    }

    /** PUT /api/vehicules/1/affecter-agence/3 */
    @PutMapping("/{idVehicule}/affecter-agence/{idAgence}")
    public VehiculeDTO affecterVehicule(@PathVariable Long idVehicule, @PathVariable Long idAgence) {
        return vehiculeService.affecterVehicule(idVehicule, idAgence);
    }

    /** PUT /api/vehicules/1/equipements/2/affecter */
    @PutMapping("/{idVehicule}/equipements/{idEquipement}/affecter")
    public VehiculeDTO affecterEquipement(@PathVariable Long idVehicule, @PathVariable Long idEquipement) {
        return vehiculeService.affecterEquipement(idVehicule, idEquipement);
    }

    /** PUT /api/vehicules/1/equipements/2/desaffecter */
    @PutMapping("/{idVehicule}/equipements/{idEquipement}/desaffecter")
    public VehiculeDTO desaffecterEquipement(@PathVariable Long idVehicule, @PathVariable Long idEquipement) {
        return vehiculeService.desaffecterEquipement(idVehicule, idEquipement);
    }

    // =====================================================================
    // Atelier Keywords
    // =====================================================================

    @Operation(summary = "1. Véhicules d'une marque précise")
    @GetMapping("/recherche/marque")
    public List<VehiculeDTO> parMarque(@RequestParam String marque) {
        return vehiculeService.rechercherParMarque(marque);
    }

    @Operation(summary = "2. Véhicules d'une catégorie donnée")
    @GetMapping("/recherche/categorie")
    public List<VehiculeDTO> parCategorie(@RequestParam CategorieVehicule categorie) {
        return vehiculeService.rechercherParCategorie(categorie);
    }

    @Operation(summary = "3. Véhicules ayant un statut (DISPONIBLE par défaut)")
    @GetMapping("/recherche/statut")
    public List<VehiculeDTO> parStatut(@RequestParam(defaultValue = "DISPONIBLE") StatutVehicule statut) {
        return vehiculeService.rechercherParStatut(statut);
    }

    @Operation(summary = "5. Véhicules dont la marque contient une chaîne")
    @GetMapping("/recherche/marque-contient")
    public List<VehiculeDTO> marqueContient(@RequestParam String chaine) {
        return vehiculeService.rechercherMarqueContenant(chaine);
    }

    @Operation(summary = "6. Véhicules dont le modèle commence par une chaîne")
    @GetMapping("/recherche/modele-commence")
    public List<VehiculeDTO> modeleCommence(@RequestParam String prefixe) {
        return vehiculeService.rechercherModeleCommencantPar(prefixe);
    }

    @Operation(summary = "8. Véhicules dont le tarif est > seuil (100 DT par défaut)")
    @GetMapping("/recherche/tarif-superieur")
    public List<VehiculeDTO> tarifSuperieur(@RequestParam(defaultValue = "100") BigDecimal seuil) {
        return vehiculeService.rechercherTarifSuperieur(seuil);
    }

    @Operation(summary = "9. Véhicules dont le tarif est < seuil (50 DT par défaut)")
    @GetMapping("/recherche/tarif-inferieur")
    public List<VehiculeDTO> tarifInferieur(@RequestParam(defaultValue = "50") BigDecimal seuil) {
        return vehiculeService.rechercherTarifInferieur(seuil);
    }

    @Operation(summary = "10. Véhicules dont le tarif est >= seuil (80 DT par défaut)")
    @GetMapping("/recherche/tarif-minimum")
    public List<VehiculeDTO> tarifMinimum(@RequestParam(defaultValue = "80") BigDecimal seuil) {
        return vehiculeService.rechercherTarifSuperieurOuEgal(seuil);
    }

    @Operation(summary = "11. Véhicules d'une marque ET disponibles")
    @GetMapping("/recherche/marque-disponible")
    public List<VehiculeDTO> marqueDisponible(@RequestParam String marque) {
        return vehiculeService.rechercherMarqueDisponible(marque);
    }

    @Operation(summary = "12. Véhicules de catégorie SUV OU BERLINE (modifiable)")
    @GetMapping("/recherche/deux-categories")
    public List<VehiculeDTO> deuxCategories(
            @RequestParam(defaultValue = "SUV") CategorieVehicule categorie1,
            @RequestParam(defaultValue = "BERLINE") CategorieVehicule categorie2) {
        return vehiculeService.rechercherDeuxCategories(categorie1, categorie2);
    }

    @Operation(summary = "13. Véhicules d'une marque ET tarif < seuil (100 DT par défaut)")
    @GetMapping("/recherche/marque-tarif-inferieur")
    public List<VehiculeDTO> marqueTarifInferieur(@RequestParam String marque,
                                                  @RequestParam(defaultValue = "100") BigDecimal seuil) {
        return vehiculeService.rechercherMarqueTarifInferieur(marque, seuil);
    }

    @Operation(summary = "17. Véhicules disponibles triés par tarif croissant")
    @GetMapping("/tri/disponibles-tarif-croissant")
    public List<VehiculeDTO> disponiblesTarifCroissant() {
        return vehiculeService.disponiblesParTarifCroissant();
    }

    @Operation(summary = "18. Véhicules triés par tarif décroissant")
    @GetMapping("/tri/tarif-decroissant")
    public List<VehiculeDTO> tarifDecroissant() {
        return vehiculeService.tousParTarifDecroissant();
    }

    // =====================================================================
    // Atelier JPQL
    // =====================================================================

    @Operation(summary = "JPQL : véhicules appartenant à une agence")
    @GetMapping("/agence/{idAgence}")
    public List<VehiculeDTO> getVehiculesByAgence(@PathVariable Long idAgence) {
        return vehiculeService.getVehiculesByAgence(idAgence);
    }

    @Operation(summary = "JPQL : nombre de véhicules de chaque agence")
    @GetMapping("/statistiques/par-agence")
    public List<StatistiqueDTO> countVehiculesByAgence() {
        return vehiculeService.countVehiculesByAgence();
    }
}
