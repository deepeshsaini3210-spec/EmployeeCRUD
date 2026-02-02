package com.example.employeecrud.project_service.service;

import com.example.employeecrud.project_api.pojo.request.EmployeeRequest;
import com.example.employeecrud.project_api.pojo.response.EmployeeResponse;
import com.example.employeecrud.project_service.entity.EmployeeModel;
import com.example.employeecrud.project_service.repository.EmployeeRepository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
public class EmployeeService implements com.example.employeecrud.project_api.service.EmployeeService {

    private EntityManager entityManager;

    private static final String EMP_ID_PREFIX = "EMP_";
    private static final String DEFAULT_EMP_ID = "EMP_001";

    private final EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    @Override
    public EmployeeResponse createEmployee(EmployeeRequest employeeRequest) {
        String empId = findLastEmpId();
        EmployeeModel emp = EmployeeModel.builder()
                .contact(employeeRequest.getContact())
                .empId(empId)
                .name(employeeRequest.getName())
                .gender(employeeRequest.getGender())
                .address(employeeRequest.getAddress())
                .email(employeeRequest.getEmail())
                .salary(employeeRequest.getSalary())
                .build();

                String SQL = """
                    INSERT INTO Employee (emp_id, name, email, gender, salary)
                    VALUES (:emp_id, :name, :email, :gender, :salary)
                    """;
                    
        EmployeeModel result = employeeRepository.save(emp);
        return mapToResponse(result);
    }

    private String findLastEmpId() {
        String lastEmpId = employeeRepository.findLastEmpId();
        if (lastEmpId == null) {
            return DEFAULT_EMP_ID;
        }
        int lastNumber = Integer.parseInt(lastEmpId.split("_")[1]);
        int newNumber = lastNumber + 1;
        return String.format("%s%03d", EMP_ID_PREFIX, newNumber);
    }

    private EmployeeResponse mapToResponse(EmployeeModel result) {
        EmployeeResponse res = new EmployeeResponse();
        res.setId(result.getId());
        res.setSalary(result.getSalary());
        res.setGender(result.getGender());
        res.setName(result.getName());
        res.setEmpId(result.getEmpId());
        res.setEmail(result.getEmail());
        res.setContact(result.getContact());
        res.setAddress(result.getAddress());
        res.setCreateAt(result.getCreateAt());
        res.setUpdateAt(result.getUpdateAt());
        return res;
    }

    @Override
    public List<EmployeeModel> getEmployee() {
        return employeeRepository.findAll();
    }

    @Override
    public EmployeeModel getEmployeeById(Long id) {
        return employeeRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(String.format("Employee not found for id: %s", id)));
    }

    @Override
    public String deleteEmployee(Long id) {
        employeeRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(String.format("Employee not found for id: %s", id)));
        employeeRepository.deleteById(id);
        return "delete Successfully ";
    }

    @Override
    public EmployeeResponse updateEmployee(Long id, EmployeeRequest employeeData) {
        EmployeeModel emp = employeeRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(String.format("Employee not found for id: %s", id)));

        emp.setGender(employeeData.getGender());
        emp.setEmail(employeeData.getEmail());
        emp.setAddress(employeeData.getAddress());
        emp.setName(employeeData.getName());
        emp.setContact(employeeData.getContact());
        emp.setSalary(employeeData.getSalary());

        EmployeeModel data = employeeRepository.save(emp);
        return mapToResponse(data);
    }
}