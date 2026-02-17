package com.leandro.academic.Enrollment.repository;

import com.leandro.academic.Enrollment.entity.Enrollment;
import com.leandro.academic.Enrollment.enums.EnrollmentStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface EnrollmentRepository extends JpaRepository<Enrollment, UUID> {
    boolean existsByStudentIdAndCourseIdAndStatus(UUID studentId, Integer courseId, EnrollmentStatus status);
}
