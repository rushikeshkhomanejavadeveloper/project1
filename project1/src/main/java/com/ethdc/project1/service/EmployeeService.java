package com.ethdc.project1.service;


import com.ethdc.project1.dto.request.EmployeeRequestDTO;
import com.ethdc.project1.dto.response.EmployeeResponseDTO;

import java.util.List;

public interface EmployeeService {

    List<EmployeeResponseDTO> getEmployee();
    EmployeeResponseDTO createEmployee(EmployeeRequestDTO employeeRequestDTO);
    EmployeeResponseDTO updateEmployee(EmployeeRequestDTO employeeRequestDTO,String employeeId);
    EmployeeResponseDTO getEmployeeById(String employeeId);


}