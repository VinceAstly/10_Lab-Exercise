package com.appdev.petel.cabungcagg4.Service;

import com.appdev.petel.cabungcagg4.Entity.EmployeeEntity;
import com.appdev.petel.cabungcagg4.Repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service 
public class EmployeeService { 
    
    @Autowired 
    EmployeeRepository erepo; 
    
    public EmployeeService() { 
        super(); 
        // TODO Auto-generated constructor stub 
    } 
    
    // Create of CRUD  
    public EmployeeEntity postEmployeeRecord(EmployeeEntity employee) { 
        return erepo.save(employee); 
    } 
    
    // Read of CRUD  
    public List<EmployeeEntity> getAllEmployees() { 
        return erepo.findAll(); 
    } 
}
