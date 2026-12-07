package tn.esprit.autoloc.service;

import org.springframework.stereotype.Service;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.dto.AgenceDTO;
import tn.esprit.autoloc.dto.AgenceRequestDTO;
import tn.esprit.autoloc.mapper.AgenceMapper;
import tn.esprit.autoloc.repository.AgenceRepository;

@Service
public class AgenceService extends AbstractCrudService<Agence, AgenceDTO, AgenceRequestDTO> {

    public AgenceService(AgenceRepository repository, AgenceMapper mapper) {
        super(repository, mapper, "Agence");
    }
}
