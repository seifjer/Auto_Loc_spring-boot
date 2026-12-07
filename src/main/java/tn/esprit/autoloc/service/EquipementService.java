package tn.esprit.autoloc.service;

import org.springframework.stereotype.Service;
import tn.esprit.autoloc.domain.Equipement;
import tn.esprit.autoloc.dto.EquipementDTO;
import tn.esprit.autoloc.dto.EquipementRequestDTO;
import tn.esprit.autoloc.mapper.EquipementMapper;
import tn.esprit.autoloc.repository.EquipementRepository;

@Service
public class EquipementService extends AbstractCrudService<Equipement, EquipementDTO, EquipementRequestDTO> {

    public EquipementService(EquipementRepository repository, EquipementMapper mapper) {
        super(repository, mapper, "Equipement");
    }
}
