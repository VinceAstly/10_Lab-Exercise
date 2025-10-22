package com.appdev.petel.cabungcagg4.Controller;

import com.appdev.petel.cabungcagg4.Entity.EmployeeEntity;
import com.appdev.petel.cabungcagg4.Service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController 
@RequestMapping(method = RequestMethod.GET, path = "/api/employee") 
public class EmployeeController { 

    @Autowired 
    EmployeeService eserv; 

    @GetMapping("/print") 
    public String print() { 
        return "Hello, Vince Cabungcag"; 
    } 

    // Create of CRUD  
    @PostMapping("/postemployeerecord") 
    public EmployeeEntity postEmployeeRecord(@RequestBody EmployeeEntity employee) { 
        return eserv.postEmployeeRecord(employee); 
    } 

    // Read of CRUD  
    @GetMapping("/getAllEmployees") 
    public List<EmployeeEntity> getAllEmployees() { 
        return eserv.getAllEmployees(); 
    } 
}
