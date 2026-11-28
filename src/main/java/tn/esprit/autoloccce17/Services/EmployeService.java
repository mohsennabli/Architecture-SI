package tn.esprit.autoloccce17.Services;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.autoloccce17.DTO.EmployeDTO;
import tn.esprit.autoloccce17.Entities.Employe;
import tn.esprit.autoloccce17.Mappers.EmployeMapper;

import java.util.List;
@Service
@AllArgsConstructor
public class EmployeService implements IEmployeeService{
    private EmployeMapper employeMapper;

    @Override
    public EmployeDTO addEmployee(Employe e) {
        return null;
    }

    @Override
    public void deleteEmployee(Employe e) {

    }

    @Override
    public List<EmployeDTO> findAllEmployees() {
        return employeMapper.toDTOs(List.of());
    }

    @Override
    public EmployeDTO updateEmployee(Employe e) {
        return null;
    }
}
