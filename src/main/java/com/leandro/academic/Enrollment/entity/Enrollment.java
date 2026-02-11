package com.leandro.academic.Enrollment.entity;

import com.leandro.academic.Enrollment.enums.EnrollmentStatus;
import com.leandro.academic.course.entity.Course;
import com.leandro.academic.shared.model.Auditable;
import com.leandro.academic.student.entity.Student;
import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;

@Entity
@Setter @Getter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "enrollments")
public class Enrollment extends Auditable {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne
    @JoinColumn(name = "course_id")
    @ToString.Exclude
    private Course course;

    @ManyToOne
    @JoinColumn(name = "student_id")
    @ToString.Exclude
    private Student student;

    @Enumerated(EnumType.STRING)
    private EnrollmentStatus status;

    private Double grade;

}
