package com.ethdc.project1.dto.request;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.ethdc.project1.utils.common.Status;
import jakarta.validation.constraints.*;
import lombok.*;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@ToString
public class EmployeeRequestDTO {

    @NotBlank(message = "First name is required")
    @Size(max = 100)
    private String firstName;

    @NotBlank(message = "Last name is required")
    @Size(max = 100)
    private String lastName;

private Status status;

    // Getters and Setters
}