package com.ethdc.project1.controller;

import com.ethdc.project1.dto.request.EmployeeRequestDTO;
import com.ethdc.project1.dto.response.ApiResponse;
import com.ethdc.project1.dto.response.EmployeeResponseDTO;
import com.ethdc.project1.service.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/v1/employee")
public class EmployeeController {


    private final EmployeeService employeeService;



    @GetMapping
    public ResponseEntity<ApiResponse<List<EmployeeResponseDTO>>> getEmployee()
    {
       List<EmployeeResponseDTO> listOfEmployeeDTO= employeeService.getEmployee();
       ApiResponse<List<EmployeeResponseDTO>> response=ApiResponse.<List<EmployeeResponseDTO>>
        builder()
               .success(true)
               .message("Employee Fetched Successfully")
               .data(listOfEmployeeDTO)
               .timestamp(LocalDateTime.now())
               .build();
        return ResponseEntity.ok(response);
    }

    @PostMapping
    public ResponseEntity<ApiResponse<EmployeeResponseDTO>> createEmployee(@RequestBody EmployeeRequestDTO employeeRequestDTO)
    {
     EmployeeResponseDTO employee= employeeService.createEmployee(employeeRequestDTO);
        ApiResponse<EmployeeResponseDTO> response=ApiResponse.<EmployeeResponseDTO>builder()
                .success(true)
                .message("Resource Created successfully")
                .data(employee)
                .timestamp(LocalDateTime.now())
                .build();
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<ApiResponse<EmployeeResponseDTO>> updateEmployeeDetails(@RequestBody EmployeeRequestDTO employeeRequestDTO,@PathVariable("id") String employeeId){
        EmployeeResponseDTO employee= employeeService.updateEmployee(employeeRequestDTO,employeeId);
        ApiResponse<EmployeeResponseDTO> response=ApiResponse.<EmployeeResponseDTO>builder()
                .success(true)
                .message("Resource Updated successfully")
                .data(employee)
                .timestamp(LocalDateTime.now())
                .build();
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }
    @GetMapping("{id}")
    public ResponseEntity<ApiResponse<EmployeeResponseDTO>> getEmployeeById(@PathVariable("id") String employeeId)
    {
        EmployeeResponseDTO listOfEmployeeDTO= employeeService.getEmployeeById(employeeId);
        ApiResponse<EmployeeResponseDTO> response=ApiResponse.<EmployeeResponseDTO>
                        builder()
                .success(true)
                .message("Employee Fetched Successfully by Id")
                .data(listOfEmployeeDTO)
                .timestamp(LocalDateTime.now())
                .build();
        return ResponseEntity.ok(response);
    }

}
