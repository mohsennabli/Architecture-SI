package tn.esprit.autoloccce17.Services;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autoloccce17.DTO.PaiementDTO;
import tn.esprit.autoloccce17.Entities.Equipement;
import tn.esprit.autoloccce17.Entities.Paiement;
import tn.esprit.autoloccce17.Mappers.PaiementMapper;

import java.util.List;
@Service
@AllArgsConstructor
public class PaiementService implements IPaiementService {
    private PaiementMapper paiementMapper;

    @Override
    public PaiementDTO createPaiement(Equipement equipement) {
        return null;
    }

    @Override
    public void deletePaiement(Equipement equipement) {

    }

    @Override
    public List<PaiementDTO> findAllPaiements() {
        return paiementMapper.toDTOs(List.of());
    }

    @Override
    public PaiementDTO UpdatePaiement(Equipement equipement) {
        return null;
    }
}
