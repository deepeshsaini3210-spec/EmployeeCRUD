package com.example.employeecrud.project_service.service;

import com.example.employeecrud.project_api.pojo.request.EmployeeRequest;
import com.example.employeecrud.project_api.pojo.response.EmployeeResponse;
import com.example.employeecrud.project_service.entity.EmployeeModel;
import com.example.employeecrud.project_service.repository.EmployeeRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService implements com.example.employeecrud.project_api.service.EmployeeService {


    private EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository){
        this.employeeRepository=employeeRepository;
    }


    public static int AddTwoNumber(int a, int b){
        int result =a+b;
        return result ;
    }

    @Override
    public EmployeeResponse CreateEmployee(EmployeeRequest Employee) {

        String Emp_ID=findLastEmpId();
        EmployeeModel emp=EmployeeModel.builder()
                .contact(Employee.getContact())
                .Emp_Id(Emp_ID)
                .name(Employee.getName())
                .Gender(Employee.getGender())
                .Address(Employee.getAddress())
                .email(Employee.getEmail())
                .salary(Employee.getSalary())
                .build();

        EmployeeModel result=employeeRepository.save(emp);

        return MaptoResponse(result);
    }

    private String findLastEmpId() {

        String Emp_Id=employeeRepository.findLastEmpId();

        if(Emp_Id==null){
            return "EMP_001";
        }
        int LastNumber =Integer.parseInt(Emp_Id.split("_")[1]);
        int newNumew=LastNumber+1;
        return String.format("EMP_%03d",newNumew);
    }

    private EmployeeResponse MaptoResponse(EmployeeModel result) {
        EmployeeResponse res=new EmployeeResponse();
        res.setId(result.getId());
        res.setSalary(result.getSalary());
        res.setGender(result.getGender());
        res.setName(result.getName());
        res.setEmp_Id(result.getEmp_Id());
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
    public EmployeeModel getEmployeeById(Long Id) {
       return employeeRepository.findById(Id).orElseThrow(()->{
           return new EntityNotFoundException("id not Found"+Id);
       });
    }



    @Override
    public String deleteEmployee(Long Id) {
        employeeRepository.findById(Id).orElseThrow(()->{
            return new EntityNotFoundException("id not Found"+Id);});
        employeeRepository.deleteById(Id);
        return "delete Successfully ";
    }

    public EmployeeResponse updateEmployee(Long id, EmployeeRequest employeeData) {
        EmployeeModel emp;
        emp = employeeRepository.findById(id).orElseThrow(()->{
            return new EntityNotFoundException("id not Found"+id);});

        emp.setGender(employeeData.getGender());
        emp.setEmail(employeeData.getEmail());
        emp.setAddress(employeeData.getAddress());
        emp.setName(employeeData.getName());
        emp.setContact(employeeData.getContact());
        emp.setSalary(employeeData.getSalary());

        EmployeeModel data= employeeRepository.save(emp);

        return MaptoResponse(data);

}

}