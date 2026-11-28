package tn.esprit.autoloccce17.Services;

import tn.esprit.autoloccce17.DTO.EmployeDTO;
import tn.esprit.autoloccce17.Entities.Employe;

import java.util.List;

public interface IEmployeeService {

    EmployeDTO addEmployee(Employe e);
    void deleteEmployee(Employe e);
    List<EmployeDTO> findAllEmployees();
    EmployeDTO updateEmployee(Employe e);

}
