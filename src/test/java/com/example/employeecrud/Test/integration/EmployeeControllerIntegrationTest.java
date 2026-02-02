package com.example.employeecrud.Test.integration;

import com.example.employeecrud.project_api.pojo.request.EmployeeRequest;
import com.example.employeecrud.project_api.pojo.response.EmployeeResponse;
import com.example.employeecrud.project_app.controller.EmployeeControllerImpl;
import com.example.employeecrud.project_app.exception.GlobalExceptionHandler;
import com.example.employeecrud.project_service.entity.EmployeeModel;
import com.example.employeecrud.project_service.entity.GenderType;
import com.example.employeecrud.project_service.service.EmployeeService;
import jakarta.persistence.EntityNotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.context.annotation.Import;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDateTime;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(controllers = EmployeeControllerImpl.class)
@ActiveProfiles("test")
@Import(GlobalExceptionHandler.class)
class EmployeeControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private EmployeeService employeeService;

    private EmployeeRequest employeeRequest;
    private EmployeeResponse employeeResponse;
    private EmployeeModel employeeModel;

    @BeforeEach
    void setUp() {
        employeeRequest = new EmployeeRequest();
        employeeRequest.setName("John Doe");
        employeeRequest.setEmail("john@example.com");
        employeeRequest.setContact("9876543210");
        employeeRequest.setAddress("Test Address");
        employeeRequest.setGender(GenderType.MALE);
        employeeRequest.setSalary(50000.0);

        employeeResponse = new EmployeeResponse();
        employeeResponse.setId(1L);
        employeeResponse.setEmpId("EMP_001");
        employeeResponse.setName("John Doe");
        employeeResponse.setEmail("john@example.com");
        employeeResponse.setGender(GenderType.MALE);
        employeeResponse.setSalary(50000.0);
        employeeResponse.setCreateAt(LocalDateTime.now());
        employeeResponse.setUpdateAt(LocalDateTime.now());

        employeeModel = EmployeeModel.builder()
                .id(1L)
                .empId("EMP_001")
                .name("John Doe")
                .email("john@example.com")
                .gender(GenderType.MALE)
                .salary(50000.0)
                .build();
    }

    @Nested
    @DisplayName("POST /api/employee/register")
    class CreateEmployee {

        @Test
        @DisplayName("should return 200 and created employee when valid request")
        void createEmployee_ValidRequest_Returns200() throws Exception {
            when(employeeService.createEmployee(any(EmployeeRequest.class))).thenReturn(employeeResponse);

            mockMvc.perform(post("/api/employee/register")
                            .contentType(MediaType.APPLICATION_JSON)
                            .content(toJson(employeeRequest)))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$.empId").value("EMP_001"))
                    .andExpect(jsonPath("$.name").value("John Doe"))
                    .andExpect(jsonPath("$.email").value("john@example.com"));

            verify(employeeService, times(1)).createEmployee(any(EmployeeRequest.class));
        }
    }

    @Nested
    @DisplayName("GET /api/employee/allEmployee")
    class GetAllEmployees {

        @Test
        @DisplayName("should return 200 and list of employees")
        void getEmployee_Returns200WithList() throws Exception {
            List<EmployeeModel> employees = List.of(employeeModel);
            when(employeeService.getEmployee()).thenReturn(employees);

            mockMvc.perform(get("/api/employee/allEmployee"))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$[0].empId").value("EMP_001"))
                    .andExpect(jsonPath("$[0].name").value("John Doe"));

            verify(employeeService, times(1)).getEmployee();
        }

        @Test
        @DisplayName("should return 200 and empty list when no employees")
        void getEmployee_EmptyList_Returns200() throws Exception {
            when(employeeService.getEmployee()).thenReturn(List.of());

            mockMvc.perform(get("/api/employee/allEmployee"))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$").isArray())
                    .andExpect(jsonPath("$").isEmpty());

            verify(employeeService, times(1)).getEmployee();
        }
    }

    @Nested
    @DisplayName("GET /api/employee/employeeById/{id}")
    class GetEmployeeById {

        @Test
        @DisplayName("should return 200 and employee when id exists")
        void getEmployeeById_Exists_Returns200() throws Exception {
            when(employeeService.getEmployeeById(1L)).thenReturn(employeeModel);

            mockMvc.perform(get("/api/employee/employeeById/1"))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$.id").value(1))
                    .andExpect(jsonPath("$.empId").value("EMP_001"))
                    .andExpect(jsonPath("$.name").value("John Doe"));

            verify(employeeService, times(1)).getEmployeeById(1L);
        }

        @Test
        @DisplayName("should return 404 when employee not found")
        void getEmployeeById_NotFound_Returns404() throws Exception {
            when(employeeService.getEmployeeById(999L))
                    .thenThrow(new EntityNotFoundException("Employee not found for id: 999"));

            mockMvc.perform(get("/api/employee/employeeById/999"))
                    .andExpect(status().isNotFound());

            verify(employeeService, times(1)).getEmployeeById(999L);
        }
    }

    @Nested
    @DisplayName("PUT /api/employee/updateEmployee/{id}")
    class UpdateEmployee {

        @Test
        @DisplayName("should return 200 and updated employee when valid request")
        void updateEmployee_ValidRequest_Returns200() throws Exception {
            employeeRequest.setName("Jane Doe");
            employeeResponse.setName("Jane Doe");
            when(employeeService.updateEmployee(eq(1L), any(EmployeeRequest.class))).thenReturn(employeeResponse);

            mockMvc.perform(put("/api/employee/updateEmployee/1")
                            .contentType(MediaType.APPLICATION_JSON)
                            .content(toJson(employeeRequest)))
                    .andExpect(status().isOk())
                    .andExpect(jsonPath("$.name").value("Jane Doe"));

            verify(employeeService, times(1)).updateEmployee(eq(1L), any(EmployeeRequest.class));
        }

        @Test
        @DisplayName("should return 404 when employee to update not found")
        void updateEmployee_NotFound_Returns404() throws Exception {
            when(employeeService.updateEmployee(eq(999L), any(EmployeeRequest.class)))
                    .thenThrow(new EntityNotFoundException("Employee not found for id: 999"));

            mockMvc.perform(put("/api/employee/updateEmployee/999")
                            .contentType(MediaType.APPLICATION_JSON)
                            .content(toJson(employeeRequest)))
                    .andExpect(status().isNotFound());

            verify(employeeService, times(1)).updateEmployee(eq(999L), any(EmployeeRequest.class));
        }
    }

    @Nested
    @DisplayName("DELETE /api/employee/deleteEmployee/{id}")
    class DeleteEmployee {

        @Test
        @DisplayName("should return 200 when employee deleted successfully")
        void deleteEmployee_Exists_Returns200() throws Exception {
            when(employeeService.deleteEmployee(1L)).thenReturn("delete Successfully ");

            mockMvc.perform(delete("/api/employee/deleteEmployee/1"))
                    .andExpect(status().isOk())
                    .andExpect(content().string("delete Successfully "));

            verify(employeeService, times(1)).deleteEmployee(1L);
        }

        @Test
        @DisplayName("should return 404 when employee to delete not found")
        void deleteEmployee_NotFound_Returns404() throws Exception {
            when(employeeService.deleteEmployee(999L))
                    .thenThrow(new EntityNotFoundException("Employee not found for id: 999"));

            mockMvc.perform(delete("/api/employee/deleteEmployee/999"))
                    .andExpect(status().isNotFound());

            verify(employeeService, times(1)).deleteEmployee(999L);
        }
    }

    private static String toJson(EmployeeRequest request) {
        return String.format("""
                {"name":"%s","email":"%s","contact":"%s","address":"%s","gender":"%s","salary":%s}
                """,
                request.getName(), request.getEmail(), request.getContact(),
                request.getAddress(), request.getGender(), request.getSalary());
    }
}
