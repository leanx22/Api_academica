package com.leandro.academic.Enrollment.dto;

import com.leandro.academic.Enrollment.enums.EnrollmentStatus;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.Data;

import java.util.UUID;

@Data
public class EnrollmentPatchDTO {

    private EnrollmentStatus enrollmentStatus;

    @Min(1)
    @Max(10)
    private Double grade;

}
