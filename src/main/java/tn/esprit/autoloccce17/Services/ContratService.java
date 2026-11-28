package tn.esprit.autoloccce17.Services;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autoloccce17.DTO.ContratDTO;
import tn.esprit.autoloccce17.Entities.Contrat;
import tn.esprit.autoloccce17.Mappers.ContratMapper;

import java.util.List;
@Service
@AllArgsConstructor
public class ContratService implements IContratService {
    private ContratMapper contratMapper;

    @Override
    public ContratDTO addContrat(Contrat contrat) {
        return null;
    }

    @Override
    public void deleteContrat(Contrat contrat) {

    }

    @Override
    public ContratDTO updateContrat(Contrat contrat) {
        return null;
    }

    @Override
    public List<ContratDTO> findAllContrats() {
        return contratMapper.toDTOs(List.of());
    }
}
