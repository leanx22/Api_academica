package com.leandro.academic.Enrollment.service;

import com.leandro.academic.Enrollment.dto.EnrollmentCreateDTO;
import com.leandro.academic.Enrollment.dto.EnrollmentPatchDTO;
import com.leandro.academic.Enrollment.dto.EnrollmentResponseDTO;
import com.leandro.academic.Enrollment.entity.Enrollment;
import com.leandro.academic.Enrollment.enums.EnrollmentStatus;
import com.leandro.academic.Enrollment.mapper.EnrollmentMapper;
import com.leandro.academic.Enrollment.repository.EnrollmentRepository;
import com.leandro.academic.course.dto.CourseResponseDTO;
import com.leandro.academic.course.entity.Course;
import com.leandro.academic.course.repository.CourseRepository;
import com.leandro.academic.shared.exceptions.NotFoundException;
import com.leandro.academic.student.entity.Student;
import com.leandro.academic.student.repository.StudentRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@Transactional(readOnly = true)
public class EnrollmentService {

    private final EnrollmentRepository enrollmentRepository;
    private final CourseRepository courseRepository;
    private final StudentRepository studentRepository;
    private final EnrollmentMapper enrollmentMapper;

    public EnrollmentService(
            EnrollmentRepository enrollmentRepository,
            EnrollmentMapper enrollmentMapper,
            CourseRepository courseRepository,
            StudentRepository studentRepository) {
        this.enrollmentRepository = enrollmentRepository;
        this.enrollmentMapper = enrollmentMapper;
        this.courseRepository = courseRepository;
        this.studentRepository = studentRepository;
    }

    public EnrollmentResponseDTO findById(UUID id) {
        Enrollment result = this.enrollmentRepository.findById(id).orElseThrow(
                ()->new NotFoundException("Enrollment")
        );
        return this.enrollmentMapper.toResponseDTO(result);
    }

    public Page<EnrollmentResponseDTO> findAll(int page, int size){
        size = Math.min(size, 10);
        Pageable pageable = PageRequest.of(page, size, Sort.by("createdAt").ascending());
        Page<Enrollment> courses = this.enrollmentRepository.findAll(pageable);
        return courses.map(enrollmentMapper::toResponseDTO);
    }

    @Transactional
    public EnrollmentResponseDTO enroll(EnrollmentCreateDTO enrollmentCreateDTO) {
        Student student = this.studentRepository.findById(enrollmentCreateDTO.getStudentId()).orElseThrow(
                ()->new NotFoundException("Student")
        );

        Course course = this.courseRepository.findById(enrollmentCreateDTO.getCourseId()).orElseThrow(
                ()->new NotFoundException("Course")
        );

        boolean inProgress = this.enrollmentRepository.existsByStudentIdAndCourseIdAndStatus(
                student.getId(),
                course.getId(),
                EnrollmentStatus.IN_PROGRESS
        );

        if(inProgress) {
            throw new IllegalStateException("Enrollment already exists");
        }

        Enrollment enrollment = new Enrollment();
        enrollment.setStudent(student);
        enrollment.setCourse(course);
        enrollment.setStatus(EnrollmentStatus.IN_PROGRESS);
        enrollment.setGrade(null);
        Enrollment saved = this.enrollmentRepository.save(enrollment);

        return this.enrollmentMapper.toResponseDTO(saved);
    }

    @Transactional
    public EnrollmentResponseDTO patch(UUID id, EnrollmentPatchDTO enrollmentPatchDTO) {
        Enrollment enrollment = this.enrollmentRepository.findById(id).orElseThrow(
                ()->new NotFoundException("Enrollment")
        );
        this.enrollmentMapper.patch(enrollmentPatchDTO, enrollment);
        Enrollment saved = this.enrollmentRepository.save(enrollment);
        return enrollmentMapper.toResponseDTO(saved);
    }

    @Transactional
    public void delete(UUID id) {
        Enrollment enrollment = this.enrollmentRepository.findById(id).orElseThrow(
                ()->new NotFoundException("Enrollment")
        );
        this.enrollmentRepository.delete(enrollment);
    }

}
