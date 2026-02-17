package com.leandro.academic.Enrollment.dto;

import com.leandro.academic.Enrollment.enums.EnrollmentStatus;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EnrollmentPatchDTO {

    private EnrollmentStatus status;

    @Min(1)
    @Max(10)
    private Double grade;

}
