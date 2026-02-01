package com.example.employeecrud.project_api.service;


import com.example.employeecrud.project_api.pojo.request.EmployeeRequest;
import com.example.employeecrud.project_api.pojo.response.EmployeeResponse;
import com.example.employeecrud.project_service.entity.EmployeeModel;

import java.util.List;

public interface EmployeeService {
    public EmployeeResponse CreateEmployee(EmployeeRequest employee);
    public List<EmployeeModel> getEmployee();
    public Object getEmployeeById(Long id);
    public EmployeeResponse updateEmployee(Long id , EmployeeRequest employeeRequest);
    public String deleteEmployee(Long id );
}
