package com.appdev.petel.cabungcagg4.Service;

import com.appdev.petel.cabungcagg4.Entity.EmployeeEntity;
import com.appdev.petel.cabungcagg4.Repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class EmployeeService {

    @Autowired
    EmployeeRepository erepo;

    public EmployeeService() {
        super();
    }

    // CREATE of CRUD
    public EmployeeEntity postEmployeeRecord(EmployeeEntity employee) {
        return erepo.save(employee);
    }

    // READ of CRUD
    public List<EmployeeEntity> getAllEmployees() {
        return erepo.findAll();
    }

    // UPDATE of CRUD
    public EmployeeEntity updateEmployee(Long id, EmployeeEntity updatedEmployee) {
        Optional<EmployeeEntity> existingEmployee = erepo.findById(id);

        if (existingEmployee.isPresent()) {
            EmployeeEntity emp = existingEmployee.get();
            emp.setFirstName(updatedEmployee.getFirstName());
            emp.setLastName(updatedEmployee.getLastName());
            emp.setPosition(updatedEmployee.getPosition());
            emp.setContactNumber(updatedEmployee.getContactNumber());
            emp.setEmail(updatedEmployee.getEmail());
            return erepo.save(emp);
        } else {
            return null;
        }
    }

    // DELETE of CRUD
    public String deleteEmployee(Long id) {
        if (erepo.existsById(id)) {
            erepo.deleteById(id);
            return "Employee with ID " + id + " has been deleted successfully.";
        } else {
            return "Employee with ID " + id + " not found.";
        }
    }
}
