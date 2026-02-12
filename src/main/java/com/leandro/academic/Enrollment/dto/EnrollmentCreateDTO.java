package com.leandro.academic.Enrollment.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.UUID;

@Data
public class EnrollmentCreateDTO {

    @NotNull(message="student id is required")
    private UUID studentId;

    @NotNull(message="course id is required")
    private Integer courseId;
}
