package com.appdev.petel.cabungcagg4.Repository;

import com.appdev.petel.cabungcagg4.Entity.EmployeeEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmployeeRepository extends JpaRepository<EmployeeEntity, Long> {
    public EmployeeEntity findByEmployeeId(Long employeeId);
}