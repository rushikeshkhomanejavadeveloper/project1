package com.ethdc.project1.service;


import com.ethdc.project1.dto.request.EmployeeRequestDTO;
import com.ethdc.project1.dto.response.EmployeeResponseDTO;
import com.ethdc.project1.dto.response.PageableResponse;

import java.util.List;

public interface EmployeeService {

    PageableResponse<EmployeeResponseDTO> getEmployee(int pageNumber,int pageSize,String sortBy,String sortDir);
    EmployeeResponseDTO createEmployee(EmployeeRequestDTO employeeRequestDTO);
    EmployeeResponseDTO updateEmployee(EmployeeRequestDTO employeeRequestDTO,String employeeId);
    EmployeeResponseDTO getEmployeeById(String employeeId);
    EmployeeResponseDTO removeEmployee(String employeeId);


}