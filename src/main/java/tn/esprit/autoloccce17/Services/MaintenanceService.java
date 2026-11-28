package tn.esprit.autoloccce17.Services;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autoloccce17.DTO.MaintenanceDTO;
import tn.esprit.autoloccce17.Entities.Equipement;
import tn.esprit.autoloccce17.Entities.Maintenance;
import tn.esprit.autoloccce17.Mappers.MaintenanceMapper;
import tn.esprit.autoloccce17.Repositories.MaintenanceRepository;

import java.time.LocalDate;
import java.util.List;
@Service
@AllArgsConstructor
public class MaintenanceService implements IMaintenanceService {
    private MaintenanceRepository maintenanceRepository;
    private MaintenanceMapper maintenanceMapper;

    @Override
    public MaintenanceDTO createMaintenance(Equipement equipement) {
        return null;
    }

    @Override
    public void deleteMaintenance(Equipement equipement) {

    }

    @Override
    public MaintenanceDTO updateMaintenance(Equipement equipement) {
        return null;
    }

    @Override
    public List<MaintenanceDTO> findAllMaintenances() {
        return maintenanceMapper.toDTOs(List.of());
    }

    @Override
    public List<MaintenanceDTO> findByDateFinBetween(LocalDate debut, LocalDate fin) {
        return maintenanceMapper.toDTOs(maintenanceRepository.findByDateFinBetween(debut, fin));
    }
}
