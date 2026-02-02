package com.example.employeecrud.project_service.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Entity
@Data
@AllArgsConstructor
@RequiredArgsConstructor
@Builder
@Table(name = "Employee")
public class EmployeeModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "Emp_salary")
    private Double salary;
    @Column(name = "emp_id", unique = true)
    private String empId;
    @Column(name = "Emp_name")
    private String name;
    @Column(name = "Emp_email")
    private String email;
    @Enumerated(value = EnumType.STRING)
    @Column(name = "Emp_gender", nullable = false)
    private GenderType gender;
    @Column(name = "Emp_Address", length = 200)
    private String address;

    @Column(name = "Emp_contact", nullable = false)
    private String contact;
    @CreationTimestamp
    private LocalDateTime createAt;
    @UpdateTimestamp
    private LocalDateTime updateAt;


}
