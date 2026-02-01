package com.example.employeecrud.project_api.pojo.response;

import com.example.employeecrud.project_service.entity.GenderType;
import lombok.Data;
import lombok.RequiredArgsConstructor;

import java.time.LocalDateTime;

@Data
@RequiredArgsConstructor
public class EmployeeResponse {
    private Long Id ;
    private String Emp_Id;
    private Double salary;
    private String name;
    private String email ;
    private GenderType Gender;
    private String contact;
    private String Address;
    private LocalDateTime createAt;
    private LocalDateTime updateAt;
}
