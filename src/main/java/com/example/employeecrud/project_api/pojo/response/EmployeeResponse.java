package com.example.employeecrud.project_api.pojo.response;

import com.example.employeecrud.project_service.entity.GenderType;
import lombok.Data;
import lombok.RequiredArgsConstructor;

import java.time.LocalDateTime;

@Data
@RequiredArgsConstructor
public class EmployeeResponse {
    private Long id;
    private String empId;
    private Double salary;
    private String name;
    private String email;
    private GenderType gender;
    private String contact;
    private String address;
    private LocalDateTime createAt;
    private LocalDateTime updateAt;
}
