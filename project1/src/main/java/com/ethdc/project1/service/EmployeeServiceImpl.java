package com.ethdc.project1.service;

import com.ethdc.project1.dto.request.EmployeeRequestDTO;
import com.ethdc.project1.dto.response.EmployeeResponseDTO;
import com.ethdc.project1.dto.response.PageableResponse;
import com.ethdc.project1.entity.Employee;
import com.ethdc.project1.repository.EmployeeRepository;
import com.ethdc.project1.utils.common.Status;
import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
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
    private final EntityManager entityManager;
    private final ModelMapper modelMapper;

    @Override
    public PageableResponse<EmployeeResponseDTO> getEmployee(
            int pageNumber,int pageSize,String sortBy,String sortDir
    ){

        Sort sort = sortDir.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();

        Pageable pageable = PageRequest.of(pageNumber-1, pageSize, sort);
        Page<Employee> page = employeeRepository.findAll(pageable);





      List<EmployeeResponseDTO> listEmployeeDTO=page.getContent()
              .stream()
                      .map(employee -> modelMapper.map(
                              employee,EmployeeResponseDTO.class
                      ))
              .collect(Collectors.toList())
              ;
        PageableResponse<EmployeeResponseDTO> response = new PageableResponse<>();
        response.setContent(listEmployeeDTO);
        response.setPageNumber(page.getNumber());
        response.setPageSize(page.getSize());
        response.setTotalElements(page.getTotalElements());
        response.setTotalPages(page.getTotalPages());
        response.setLastPage(page.isLast());


        return response;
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
    @Override
    public EmployeeResponseDTO removeEmployee(String employeeId){

        Employee employee=employeeRepository.findById(employeeId).orElseThrow(()->new RuntimeException("Resource not found"));

        employee.setStatus(Status.INVALID);
        Employee updatedEmployee= employeeRepository.save(employee);
        EmployeeResponseDTO employeeDTO=modelMapper.map(updatedEmployee,EmployeeResponseDTO.class);
        return employeeDTO;
    }


}
