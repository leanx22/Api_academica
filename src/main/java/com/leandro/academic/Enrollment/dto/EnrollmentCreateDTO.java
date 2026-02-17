package com.leandro.academic.Enrollment.dto;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EnrollmentCreateDTO {

    @NotNull(message="student id is required")
    private UUID studentId;

    @NotNull(message="course id is required")
    private Integer courseId;
}
