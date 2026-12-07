package tn.esprit.autoloc.service;

import org.springframework.stereotype.Service;
import tn.esprit.autoloc.domain.Paiement;
import tn.esprit.autoloc.dto.PaiementDTO;
import tn.esprit.autoloc.dto.PaiementRequestDTO;
import tn.esprit.autoloc.mapper.PaiementMapper;
import tn.esprit.autoloc.repository.PaiementRepository;
import tn.esprit.autoloc.repository.ContratRepository;

@Service
public class PaiementService extends AbstractCrudService<Paiement, PaiementDTO, PaiementRequestDTO> {

    private final ContratRepository contratRepository;

    public PaiementService(PaiementRepository repository, PaiementMapper mapper, ContratRepository contratRepository) {
        super(repository, mapper, "Paiement");
        this.contratRepository = contratRepository;
    }

    @Override
    protected void completerEntite(PaiementRequestDTO request, Paiement paiement) {
        paiement.setContrat(charger(contratRepository, request.getIdContrat(), "Contrat"));
    }
}
