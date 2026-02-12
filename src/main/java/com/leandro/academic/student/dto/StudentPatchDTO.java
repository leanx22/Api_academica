package com.leandro.academic.student.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class StudentPatchDTO {

    @Size(min=3, max=42)
    private String firstName;

    @Size(min=3, max=52)
    private String lastName;

    @Email(message="Invalid email")
    private String email;

    @Pattern(regexp = "\\d+", message = "The 'DNI' field can only contain numbers")
    @Size(min = 7, max = 8, message = "The ID field must have between 7 and 8 characters")
    private String dni;
}
