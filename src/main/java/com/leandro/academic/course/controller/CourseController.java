package com.leandro.academic.course.controller;
import com.leandro.academic.course.dto.CourseCreateDTO;
import com.leandro.academic.course.dto.CoursePatchDTO;
import com.leandro.academic.course.dto.CourseResponseDTO;
import com.leandro.academic.course.service.CourseService;
import com.leandro.academic.shared.model.ResponseWrapper;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/courses")
public class CourseController {
    private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    @GetMapping
    public ResponseEntity<ResponseWrapper<Page<CourseResponseDTO>>> findAll(
            @RequestParam(defaultValue="0") int page,
            @RequestParam(defaultValue="5") int size
    ) {
        Page<CourseResponseDTO> results = this.courseService.findAll(page, size);
        return new ResponseWrapper<>(
                results,
                true,
                "Courses retrieved successfully")
                .createResponse();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ResponseWrapper<CourseResponseDTO>> findById(@PathVariable Integer id){
        return new ResponseWrapper<>(
                this.courseService.findById(id),
                true,
                "Course retrieved successfully"
        ).createResponse();
    }

    @PostMapping
    public ResponseEntity<ResponseWrapper<CourseResponseDTO>> save(
            @RequestBody @Valid CourseCreateDTO createDTO
    ){
        return new ResponseWrapper<>(
                this.courseService.create(createDTO),
                true,
                "Course created successfully"
        ).createResponse(HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ResponseWrapper<CourseResponseDTO>> put(
            @PathVariable Integer id,
            @RequestBody @Valid CourseCreateDTO dto
    ){
        return new ResponseWrapper<>(
                this.courseService.put(id, dto),
                true,
                "Course updated successfully"
        ).createResponse();
    }

    @PatchMapping("/{id}")
    public ResponseEntity<ResponseWrapper<CourseResponseDTO>> patch(
            @PathVariable Integer id,
            @RequestBody @Valid CoursePatchDTO dto
    ){
        return new ResponseWrapper<>(
                this.courseService.patch(id, dto),
                true,
                "Course patched successfully"
        ).createResponse();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ResponseWrapper<Void>> delete(@PathVariable Integer id){
        this.courseService.delete(id);
        return new ResponseWrapper<Void>(
                null,
                true,
                "Course deleted successfully"
        ).createResponse(HttpStatus.OK);
    }
}
