package tn.esprit.autoloc.service;

import org.springframework.stereotype.Service;
import tn.esprit.autoloc.domain.Client;
import tn.esprit.autoloc.dto.ClientDTO;
import tn.esprit.autoloc.dto.ClientRequestDTO;
import tn.esprit.autoloc.mapper.ClientMapper;
import tn.esprit.autoloc.repository.ClientRepository;

import java.time.LocalDate;

@Service
public class ClientService extends AbstractCrudService<Client, ClientDTO, ClientRequestDTO> {

    public ClientService(ClientRepository repository, ClientMapper mapper) {
        super(repository, mapper, "Client");
    }

    /** Date d'inscription = aujourd'hui si elle n'est pas fournie. */
    @Override
    protected void avantEnregistrement(Client client) {
        if (client.getDateInscription() == null) {
            client.setDateInscription(LocalDate.now());
        }
    }
}
