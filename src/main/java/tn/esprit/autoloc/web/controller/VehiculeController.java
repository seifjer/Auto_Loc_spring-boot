package tn.esprit.autoloc.web.controller;

import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import tn.esprit.autoloc.dto.VehiculeDTO;
import tn.esprit.autoloc.dto.VehiculeRequestDTO;
import tn.esprit.autoloc.service.VehiculeService;

import java.util.LinkedHashMap;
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
}
