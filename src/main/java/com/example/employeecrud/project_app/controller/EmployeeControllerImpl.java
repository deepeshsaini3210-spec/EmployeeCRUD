package com.example.employeecrud.project_app.controller;

import com.example.employeecrud.project_api.controller.EmployeeController;
import com.example.employeecrud.project_api.pojo.request.EmployeeRequest;
import com.example.employeecrud.project_api.pojo.response.EmployeeResponse;
import com.example.employeecrud.project_service.entity.EmployeeModel;
import com.example.employeecrud.project_service.service.EmployeeService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class EmployeeControllerImpl implements EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeControllerImpl(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @Override
    public ResponseEntity<EmployeeResponse> createEmployee(EmployeeRequest employeeRequest) {
        return ResponseEntity.ok(employeeService.CreateEmployee(employeeRequest));
    }

    @Override
    public ResponseEntity<List<EmployeeModel>> getEmployee() {
        return ResponseEntity.ok(employeeService.getEmployee());
    }

    @Override
    public ResponseEntity<EmployeeModel> getEmployeeById(Long id) {
        return ResponseEntity.ok(employeeService.getEmployeeById(id));
    }

    @Override
    public ResponseEntity<EmployeeResponse> updateEmployee(Long id, EmployeeRequest employeeData) {

        return ResponseEntity.ok(employeeService.updateEmployee(id, employeeData));
    }

    @Override
    public ResponseEntity<String> deleteEmployee(Long id) {
        return ResponseEntity.ok(employeeService.deleteEmployee(id));
    }
}
