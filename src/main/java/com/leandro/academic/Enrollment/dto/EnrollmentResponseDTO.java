package com.leandro.academic.Enrollment.dto;

import com.leandro.academic.Enrollment.enums.EnrollmentStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EnrollmentResponseDTO {
    private UUID id;
    private UUID studentId;
    private String studentFullName;

    private Integer courseId;
    private String courseName;

    private EnrollmentStatus status;
    private Double grade;
}
