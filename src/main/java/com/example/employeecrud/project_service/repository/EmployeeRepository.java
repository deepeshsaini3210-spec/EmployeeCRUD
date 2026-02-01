package com.example.employeecrud.project_service.repository;

import com.example.employeecrud.project_service.entity.EmployeeModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface EmployeeRepository extends JpaRepository<EmployeeModel,Long> {

    @Query(value = "SELECT emp_id FROM employee ORDER BY id DESC LIMIT 1", nativeQuery = true)
    String findLastEmpId();
}
