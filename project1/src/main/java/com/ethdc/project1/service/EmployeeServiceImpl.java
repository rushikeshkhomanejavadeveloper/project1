package com.ethdc.project1.service;

import com.ethdc.project1.dto.request.EmployeeRequestDTO;
import com.ethdc.project1.dto.response.EmployeeResponseDTO;
import com.ethdc.project1.entity.Employee;
import com.ethdc.project1.repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class EmployeeServiceImpl implements EmployeeService{

    private final EmployeeRepository employeeRepository;

    private final ModelMapper modelMapper;

    @Override
    public List<EmployeeResponseDTO> getEmployee(){

      List<Employee> listOfEmployees= employeeRepository.findAll();

      List<EmployeeResponseDTO> listEmployeeDTO=listOfEmployees.stream()
                      .map(employee -> modelMapper.map(
                              employee,EmployeeResponseDTO.class
                      ))
              .collect(Collectors.toList())
              ;


        return listEmployeeDTO;
    }
    @Override
    public EmployeeResponseDTO createEmployee(EmployeeRequestDTO employeeRequestDTO){

        Employee employeeEntity=modelMapper.map(employeeRequestDTO,Employee.class);
        String employeeId= UUID.randomUUID().toString();
        employeeEntity.setEmployeeId(employeeId);

      Employee employee= employeeRepository.save(employeeEntity);

        EmployeeResponseDTO employeeDTO=modelMapper.map(employee,EmployeeResponseDTO.class);
        return employeeDTO;
    }
    @Override
    public EmployeeResponseDTO updateEmployee(EmployeeRequestDTO employeeRequestDTO,String employeeId){

        Employee employee=employeeRepository.findById(employeeId).orElseThrow(()->new RuntimeException("Resource not found"));

        employee.setFirstName(employeeRequestDTO.getFirstName());
        Employee updatedEmployee= employeeRepository.save(employee);
        EmployeeResponseDTO employeeDTO=modelMapper.map(updatedEmployee,EmployeeResponseDTO.class);
        return employeeDTO;
    }
    @Override
    public EmployeeResponseDTO getEmployeeById(String employeeId){

        Employee employee=employeeRepository.findById(employeeId).orElseThrow(()->new RuntimeException("Resource not found"));
        EmployeeResponseDTO employeeDTO=modelMapper.map(employee,EmployeeResponseDTO.class);


        return employeeDTO;
    }
}
