package com.ethdc.project1.dto.response;

import com.ethdc.project1.utils.common.Status;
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

    private Status status;

    // Getters and Setters
}