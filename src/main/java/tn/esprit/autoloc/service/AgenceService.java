package tn.esprit.autoloc.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.dto.AgenceDTO;
import tn.esprit.autoloc.dto.AgenceRequestDTO;
import tn.esprit.autoloc.mapper.AgenceMapper;
import tn.esprit.autoloc.repository.AgenceRepository;

import java.util.List;

@Service
public class AgenceService extends AbstractCrudService<Agence, AgenceDTO, AgenceRequestDTO> {

    private final AgenceRepository agenceRepository;

    public AgenceService(AgenceRepository repository, AgenceMapper mapper) {
        super(repository, mapper, "Agence");
        this.agenceRepository = repository;
    }

    // ---- Atelier Keywords ----

    /** 4. Agences situées dans une ville donnée. */
    @Transactional(readOnly = true)
    public List<AgenceDTO> rechercherParVille(String ville) {
        return mapper.toDtoList(agenceRepository.findByVilleIgnoreCase(ville));
    }

    /** 7. Agences dont le nom se termine par une chaîne. */
    @Transactional(readOnly = true)
    public List<AgenceDTO> rechercherNomTerminantPar(String suffixe) {
        return mapper.toDtoList(agenceRepository.findByNomEndingWithIgnoreCase(suffixe));
    }
}
