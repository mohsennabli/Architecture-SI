package tn.esprit.autoloccce17.Services;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autoloccce17.Entities.Equipement;
import tn.esprit.autoloccce17.Entities.Maintenance;

import java.util.List;
@Service
@AllArgsConstructor
public class MaintenanceService implements IMaintenanceService {

    @Override
    public Maintenance createMaintenance(Equipement equipement) {
        return null;
    }

    @Override
    public void deleteMaintenance(Equipement equipement) {

    }

    @Override
    public Maintenance updateMaintenance(Equipement equipement) {
        return null;
    }

    @Override
    public List<Maintenance> findAllMaintenances() {
        return List.of();
    }
}
