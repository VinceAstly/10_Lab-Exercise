package com.appdev.petel.cabungcagg4.Controller;

import com.appdev.petel.cabungcagg4.Entity.EmployeeEntity;
import com.appdev.petel.cabungcagg4.Service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping(path = "/api/employee")
public class EmployeeController {

    @Autowired
    EmployeeService eserv;

    @GetMapping("/print")
    public String print() {
        return "Hello, Vince Cabungcag";
    }

    // CREATE of CRUD
    @PostMapping("/postemployeerecord")
    public EmployeeEntity postEmployeeRecord(@RequestBody EmployeeEntity employee) {
        return eserv.postEmployeeRecord(employee);
    }

    // READ of CRUD
    @GetMapping("/getAllEmployees")
    public List<EmployeeEntity> getAllEmployees() {
        return eserv.getAllEmployees();
    }

    // UPDATE of CRUD
    @PutMapping("/updateEmployee/{id}")
    public EmployeeEntity updateEmployee(@PathVariable Long id, @RequestBody EmployeeEntity updatedEmployee) {
        return eserv.updateEmployee(id, updatedEmployee);
    }

    // DELETE of CRUD
    @DeleteMapping("/deleteEmployee/{id}")
    public String deleteEmployee(@PathVariable Long id) {
        return eserv.deleteEmployee(id);
    }
}
