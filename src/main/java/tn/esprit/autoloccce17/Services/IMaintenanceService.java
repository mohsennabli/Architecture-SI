package tn.esprit.autoloccce17.Services;

import tn.esprit.autoloccce17.DTO.MaintenanceDTO;
import tn.esprit.autoloccce17.Entities.Equipement;

import java.time.LocalDate;
import java.util.List;

public interface IMaintenanceService {

    MaintenanceDTO createMaintenance(Equipement equipement);
    void deleteMaintenance(Equipement equipement);
    MaintenanceDTO updateMaintenance(Equipement equipement);
    List<MaintenanceDTO> findAllMaintenances();
    List<MaintenanceDTO> findByDateFinBetween(LocalDate debut, LocalDate fin);
}
