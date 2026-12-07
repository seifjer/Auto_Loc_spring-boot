package tn.esprit.autoloc.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.domain.Employe;
import tn.esprit.autoloc.dto.EmployeDTO;
import tn.esprit.autoloc.dto.EmployeRequestDTO;
import tn.esprit.autoloc.mapper.EmployeMapper;
import tn.esprit.autoloc.repository.AgenceRepository;
import tn.esprit.autoloc.repository.EmployeRepository;

@Service
public class EmployeService extends AbstractCrudService<Employe, EmployeDTO, EmployeRequestDTO> {

    private final EmployeRepository employeRepository;
    private final AgenceRepository agenceRepository;

    public EmployeService(EmployeRepository repository, EmployeMapper mapper, AgenceRepository agenceRepository) {
        super(repository, mapper, "Employe");
        this.employeRepository = repository;
        this.agenceRepository = agenceRepository;
    }

    /** idAgence est facultatif : s'il est fourni, l'agence est rattachée. */
    @Override
    protected void completerEntite(EmployeRequestDTO request, Employe employe) {
        if (request.getIdAgence() != null) {
            employe.setAgence(charger(agenceRepository, request.getIdAgence(), "Agence"));
        }
    }

    /** Un employé n'appartient qu'à UNE agence : on la retire (agence = null). */
    @Transactional
    public EmployeDTO desaffecterEmploye(Long idEmploye) {
        Employe employe = findEntityById(idEmploye);
        employe.setAgence(null);
        return mapper.toDto(employeRepository.save(employe));
    }

    /** Affecte l'employé à une agence ; refuse s'il est déjà affecté (il faut désaffecter d'abord). */
    @Transactional
    public EmployeDTO affecterEmploye(Long idEmploye, Long idAgence) {
        Employe employe = findEntityById(idEmploye);
        if (employe.getAgence() != null) {
            throw new IllegalArgumentException(
                    "L'employé est déjà affecté à l'agence « " + employe.getAgence().getNom()
                            + " ». Désaffectez-le d'abord.");
        }
        Agence agence = charger(agenceRepository, idAgence, "Agence");
        employe.setAgence(agence);
        return mapper.toDto(employeRepository.save(employe));
    }
}
