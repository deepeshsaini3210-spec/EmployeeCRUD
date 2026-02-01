package com.example.employeecrud.Test.Unit.Service;


import com.example.employeecrud.project_api.pojo.request.EmployeeRequest;
import com.example.employeecrud.project_api.pojo.response.EmployeeResponse;
import com.example.employeecrud.project_service.entity.EmployeeModel;
import com.example.employeecrud.project_service.entity.GenderType;
import com.example.employeecrud.project_service.repository.EmployeeRepository;
import com.example.employeecrud.project_service.service.EmployeeService;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;


@ExtendWith(MockitoExtension.class)
 class EmployeeServiceTest {

    @InjectMocks
    EmployeeService employeeService;
    @Mock
    EmployeeRepository employeeRepository;

    EmployeeRequest request;
    EmployeeModel savedEmployee;

    @BeforeEach
    void setup() {
        request = new EmployeeRequest();
        request.setName("Deepesh");
        request.setGender(GenderType.MALE);
        request.setEmail("deepesh@gmail.com");
        request.setSalary(30000.9);
        request.setContact("9999999999");
        request.setAddress("Indore");

        savedEmployee = EmployeeModel.builder()
                .Id(1L)
                .Emp_Id("EMP_002")
                .name("Deepesh")
                .Gender(GenderType.MALE)
                .email("deepesh@gmail.com")
                .salary(30000.0)
                .contact("9999999999")
                .Address("Indore")
                .build();
    }





    @Test
    void createEmployee_WhenEmployeeExists_ShouldIncrementEmpId() {
        when(employeeRepository.findLastEmpId()).thenReturn("EMP_001");
        when(employeeRepository.save(any(EmployeeModel.class)))
                .thenReturn(savedEmployee);

        EmployeeResponse response = employeeService.CreateEmployee(request);

        assertEquals("EMP_002", response.getEmp_Id());
    }

    @Test
    void getEmployee_WhenEmployeesExist_ShouldReturnEmployeeList() {

        List<EmployeeModel> employeeList = List.of(
                EmployeeModel.builder()
                        .Id(1L)
                        .Emp_Id("EMP_001")
                        .name("Deepesh")
                        .Gender(GenderType.MALE)
                        .build(),

                EmployeeModel.builder()
                        .Id(2L)
                        .Emp_Id("EMP_002")
                        .name("Rahul")
                        .Gender(GenderType.MALE)
                        .build()
        );

        when(employeeRepository.findAll()).thenReturn(employeeList);

        List<EmployeeModel> result = employeeService.getEmployee();

        assertNotNull(result);
        assertEquals(2, result.size());
        assertEquals("EMP_001", result.get(0).getEmp_Id());

        verify(employeeRepository, times(1)).findAll();
    }
    @Test
    void getEmployeeByIdTest(){
        long EMP_Id=1L;
        when(employeeRepository.findById(EMP_Id)).thenReturn(Optional.of(savedEmployee));

        EmployeeModel response =employeeService.getEmployeeById(EMP_Id);
        assertNotNull(response);
        assertEquals(1,response.getId());
        verify(employeeRepository,times(1)).findById(EMP_Id);
    }

    @Test
    void deleteEmployeeByIdTest() {
        long empId = 1L;

        when(employeeRepository.findById(empId)).thenReturn(Optional.of(savedEmployee));
        doNothing().when(employeeRepository).deleteById(empId);

        employeeService.deleteEmployee(empId);
        verify(employeeRepository, times(1)).deleteById(empId);
    }
    @Test
    void updateEmployeeByIdTest() {

        // 1️⃣ Arrange
        long empId = 1L;

        EmployeeModel existing = new EmployeeModel();
        existing.setId(empId);
        existing.setName("Old Name");
        existing.setEmail("deppeshsaini3210@gmail.com");
        existing.setGender(GenderType.MALE);
        existing.setContact("9243046599");
        existing.setAddress("86 Balajang Mandsaur (M.P)");
        existing.setEmp_Id("EMP_002");

        EmployeeRequest updateRequest = new EmployeeRequest();
        updateRequest.setName("New Name");
        updateRequest.setEmail("Aayushsaini3210@gmail.com");
        updateRequest.setGender(GenderType.MALE);
        updateRequest.setContact("9243046599");
        updateRequest.setAddress("86 Balajang Mandsaur (M.P)");

        EmployeeModel savedEmployee = new EmployeeModel();
        savedEmployee.setId(empId);
        savedEmployee.setName("New Name");
        savedEmployee.setEmail("Aayushsaini3210@gmail.com");
        savedEmployee.setGender(GenderType.MALE);
        savedEmployee.setContact("9243046599");
        savedEmployee.setAddress("86 Balajang Mandsaur (M.P)");
        savedEmployee.setEmp_Id("EMP_002");

        when(employeeRepository.findById(empId))
                .thenReturn(Optional.of(existing));

        when(employeeRepository.save(any(EmployeeModel.class)))
                .thenReturn(savedEmployee);

        // 2️⃣ Act
        EmployeeResponse result =
                employeeService.updateEmployee(empId, updateRequest);

        // 3️⃣ Assert
        assertNotNull(result);
        assertEquals("New Name", result.getName());
        assertEquals("Aayushsaini3210@gmail.com", result.getEmail());
    }

}

