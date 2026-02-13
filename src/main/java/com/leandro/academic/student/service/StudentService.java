package com.leandro.academic.student.service;

import com.leandro.academic.shared.exceptions.NotFoundException;
import com.leandro.academic.student.dto.StudentCreateDTO;
import com.leandro.academic.student.dto.StudentPatchDTO;
import com.leandro.academic.student.dto.StudentResponseDTO;
import com.leandro.academic.student.entity.Student;
import com.leandro.academic.student.mapper.StudentMapper;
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
public class StudentService {

    private final StudentRepository studentRepository;
    private final StudentMapper studentMapper;

    public StudentService(StudentRepository studentRepository, StudentMapper studentMapper) {
        this.studentRepository = studentRepository;
        this.studentMapper = studentMapper;
    }

    public StudentResponseDTO findById(UUID id) {
        Student student = studentRepository.findById(id).orElseThrow(
                ()->new NotFoundException("Student")
        );
        return studentMapper.toResponseDTO(student);
    }

    public Page<StudentResponseDTO> findAll(int page, int size) {
        size = Math.min(10, size);
        Pageable pageable = PageRequest.of(page, size,  Sort.by("firstName").ascending());
        Page<Student> students = studentRepository.findAll(pageable);
        return students.map(studentMapper::toResponseDTO);
    }

    @Transactional
    public StudentResponseDTO create(StudentCreateDTO studentCreateDTO) {
        Student saved = this.studentRepository.save(studentMapper.toEntity(studentCreateDTO));
        return studentMapper.toResponseDTO(saved);
    }

    @Transactional
    public StudentResponseDTO patch(UUID studentId, StudentPatchDTO studentPatchDTO) {
        Student student = this.studentRepository.findById(studentId).orElseThrow(
                ()->new NotFoundException("Student")
        );

        this.studentMapper.patch(studentPatchDTO, student);
        Student updated = this.studentRepository.save(student);
        return studentMapper.toResponseDTO(updated);
    }

    @Transactional
    public StudentResponseDTO put(UUID studentId, StudentCreateDTO dto) {
        Student student = this.studentRepository.findById(studentId).orElseThrow(
                ()->new NotFoundException("Student")
        );
        student.setFirstName(dto.getFirstName());
        student.setLastName(dto.getLastName());
        student.setEmail(dto.getEmail());
        student.setDni(dto.getDni());
        Student updated = this.studentRepository.save(student);
        return studentMapper.toResponseDTO(updated);
    }

    @Transactional
    public void delete(UUID studentId) {
        Student student = this.studentRepository.findById(studentId).orElseThrow(
                ()->new NotFoundException("Student")
        );
        this.studentRepository.delete(student);
    }

}
