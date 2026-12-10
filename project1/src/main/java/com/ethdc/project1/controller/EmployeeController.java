package com.ethdc.project1.controller;

import com.ethdc.project1.dto.request.EmployeeRequestDTO;
import com.ethdc.project1.dto.response.ApiResponse;
import com.ethdc.project1.dto.response.EmployeeResponseDTO;
import com.ethdc.project1.dto.response.PageableResponse;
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
    public ResponseEntity<ApiResponse<PageableResponse<EmployeeResponseDTO>>> getEmployee(
            @RequestParam(value="pageNumber",defaultValue = "0",required = false) int pageNumber,
            @RequestParam(value="pageSize",defaultValue = "10",required = false) int pageSize,
            @RequestParam(value="sortBy",defaultValue = "name",required = false) String sortBy,
            @RequestParam(value="sortDir",defaultValue = "asc",required = false) String sortDir

    )
    {
        PageableResponse<EmployeeResponseDTO> listOfEmployeeDTO= employeeService.getEmployee(pageNumber,pageSize,sortBy,sortDir);
       ApiResponse<PageableResponse<EmployeeResponseDTO>> response=ApiResponse.
               <PageableResponse<EmployeeResponseDTO>>builder()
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
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<EmployeeResponseDTO>> removeEmployeeDetails(@PathVariable("id") String employeeId){
        EmployeeResponseDTO employee= employeeService.removeEmployee(employeeId);
        ApiResponse<EmployeeResponseDTO> response=ApiResponse.<EmployeeResponseDTO>builder()
                .success(true)
                .message("Resource Deleted successfully")
                .data(employee)
                .timestamp(LocalDateTime.now())
                .build();
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

}
