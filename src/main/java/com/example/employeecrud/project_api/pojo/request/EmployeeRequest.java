package com.example.employeecrud.project_api.pojo.request;

import com.example.employeecrud.project_service.entity.GenderType;
import lombok.Data;
import lombok.RequiredArgsConstructor;

@Data
@RequiredArgsConstructor
public class EmployeeRequest {
    private Double salary;
    private String name;
    private String email ;
    private String contact;
    private GenderType Gender;
    private String Address;


}
