package com.ethdc.project1.dto.response;

import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@ToString
public class EmployeeResponseDTO {

    private String employeeId;

    private String firstName;

    private String lastName;


    // Getters and Setters
}