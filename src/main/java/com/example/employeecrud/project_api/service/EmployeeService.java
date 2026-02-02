package com.example.employeecrud.project_api.service;


import com.example.employeecrud.project_api.pojo.request.EmployeeRequest;
import com.example.employeecrud.project_api.pojo.response.EmployeeResponse;
import com.example.employeecrud.project_service.entity.EmployeeModel;

import java.util.List;

public interface EmployeeService {
    EmployeeResponse createEmployee(EmployeeRequest employee);
    List<EmployeeModel> getEmployee();
    EmployeeModel getEmployeeById(Long id);
    EmployeeResponse updateEmployee(Long id, EmployeeRequest employeeRequest);
    String deleteEmployee(Long id);
}
