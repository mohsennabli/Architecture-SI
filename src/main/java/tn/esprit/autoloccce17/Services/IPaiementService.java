package tn.esprit.autoloccce17.Services;

import tn.esprit.autoloccce17.DTO.PaiementDTO;
import tn.esprit.autoloccce17.Entities.Equipement;

import java.util.List;

public interface IPaiementService {

    PaiementDTO createPaiement(Equipement equipement);
    void deletePaiement(Equipement equipement);
    List<PaiementDTO> findAllPaiements();
    PaiementDTO UpdatePaiement(Equipement equipement);

}
