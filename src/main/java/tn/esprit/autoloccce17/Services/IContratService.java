package tn.esprit.autoloccce17.Services;

import tn.esprit.autoloccce17.DTO.ContratDTO;
import tn.esprit.autoloccce17.Entities.Contrat;

import java.util.List;

public interface IContratService {


    ContratDTO addContrat(Contrat contrat);
    void deleteContrat(Contrat contrat);
    ContratDTO updateContrat(Contrat contrat);
    List<ContratDTO> findAllContrats();

}
