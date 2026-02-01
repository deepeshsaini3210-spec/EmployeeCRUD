package com.example.employeecrud.project_api.controller;

import com.example.employeecrud.project_api.pojo.request.EmployeeRequest;
import com.example.employeecrud.project_api.pojo.response.EmployeeResponse;
import com.example.employeecrud.project_service.entity.EmployeeModel;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/api/employee")
public interface EmployeeController {

    @PostMapping("/register")
    ResponseEntity<EmployeeResponse> createEmployee(
            @RequestBody EmployeeRequest employeeRequest);

    @GetMapping("/allEmployee")
    ResponseEntity<List<EmployeeModel>> getEmployee();

    @GetMapping("/employeeById/{id}")
    ResponseEntity<EmployeeModel> getEmployeeById(
            @PathVariable Long id);

    @PutMapping("/updateEmployee/{id}")
    ResponseEntity<EmployeeResponse> updateEmployee(
            @PathVariable Long id,
            @RequestBody EmployeeRequest employeeData);

    @DeleteMapping("/deleteEmployee/{id}")
    ResponseEntity<String> deleteEmployee(
            @PathVariable Long id);
}
