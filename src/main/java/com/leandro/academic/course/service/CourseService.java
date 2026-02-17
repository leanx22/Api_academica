package com.leandro.academic.course.service;

import com.leandro.academic.course.dto.CourseCreateDTO;
import com.leandro.academic.course.dto.CoursePatchDTO;
import com.leandro.academic.course.dto.CourseResponseDTO;
import com.leandro.academic.course.entity.Course;
import com.leandro.academic.course.mapper.CourseMapper;
import com.leandro.academic.course.repository.CourseRepository;
import com.leandro.academic.shared.exceptions.NotFoundException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class CourseService {
    private final CourseRepository courseRepository;
    private final CourseMapper courseMapper;

    public CourseService(CourseRepository courseRepository, CourseMapper courseMapper) {
        this.courseRepository = courseRepository;
        this.courseMapper = courseMapper;
    }

    public CourseResponseDTO findById(Integer id){
        Course course = this.courseRepository.findById(id).orElseThrow(
                ()->new NotFoundException("Course")
        );
        return courseMapper.toResponseDTO(course);
    }

    public Page<CourseResponseDTO> findAll(int page, int size){
        size = Math.min(10, size);
        Pageable pageable = PageRequest.of(page, size, Sort.by("name").ascending());
        Page<Course> courses = courseRepository.findAll(pageable);
        return courses.map(courseMapper::toResponseDTO);
    }

    @Transactional
    public CourseResponseDTO create(CourseCreateDTO createDTO) {
        Course saved = this.courseRepository.save(courseMapper.toEntity(createDTO));
        return courseMapper.toResponseDTO(saved);
    }

    @Transactional
    public CourseResponseDTO patch(Integer id, CoursePatchDTO patchDTO) {
        Course course = this.courseRepository.findById(id).orElseThrow(
                ()->new NotFoundException("Course")
        );
        courseMapper.patch(patchDTO, course);
        Course updated = this.courseRepository.save(course);
        return courseMapper.toResponseDTO(updated);
    }

    @Transactional
    public CourseResponseDTO put(Integer id, CourseCreateDTO dto) {
        Course course = this.courseRepository.findById(id).orElseThrow(
                ()->new NotFoundException("Course")
        );
        course.setName(dto.getName());
        course.setDescription(dto.getDescription());
        course.setActive(dto.getActive());
        Course updated = this.courseRepository.save(course);
        return courseMapper.toResponseDTO(updated);
    }

    @Transactional
    public void delete(Integer id) {
        Course course = this.courseRepository.findById(id).orElseThrow(
                ()->new NotFoundException("Course")
        );
        this.courseRepository.delete(course);
    }
}
