package com.leandro.academic.student.controller;

import com.leandro.academic.cloud.service.StorageService;
import com.leandro.academic.shared.model.ResponseWrapper;
import com.leandro.academic.student.dto.StudentCreateDTO;
import com.leandro.academic.student.dto.StudentPatchDTO;
import com.leandro.academic.student.dto.StudentResponseDTO;
import com.leandro.academic.student.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final StudentService studentService;
    private final StorageService storageService;

    public StudentController(StudentService studentService,  StorageService storageService) {
        this.studentService = studentService;
        this.storageService = storageService;
    }

    @GetMapping
    public ResponseEntity<ResponseWrapper<Page<StudentResponseDTO>>> findAll(
            @RequestParam(defaultValue="0") int page,
            @RequestParam(defaultValue="10") int size
    ){
        Page<StudentResponseDTO> result = this.studentService.findAll(page, size);
        return new ResponseWrapper<>(result, true, "Students retrieved successfully").createResponse();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ResponseWrapper<StudentResponseDTO>> findById(@PathVariable UUID id){
        StudentResponseDTO result = this.studentService.findById(id);
        return new ResponseWrapper<>(result, true, "Student retrieved successfully").createResponse();
    }

    @PostMapping("/{id}/photo")
    public ResponseEntity<Map<String,String>> uploadPhoto(
            @PathVariable UUID id,
            @RequestParam("file") MultipartFile file) throws IOException {
        String url = storageService.upload(file);
        return ResponseEntity.ok(Map.of(
                "url", url,
                "message", "Image uploaded successfully"
        ));
    }

    @PostMapping
    public ResponseEntity<ResponseWrapper<StudentResponseDTO>> create(@Valid @RequestBody StudentCreateDTO createDTO){
        return new ResponseWrapper<>(
                this.studentService.create(createDTO),
                true,
                "Student created successfully")
                .createResponse(HttpStatus.CREATED);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<ResponseWrapper<StudentResponseDTO>> patch(
            @PathVariable UUID id,
            @Valid @RequestBody StudentPatchDTO patchDTO
    ){
        return new ResponseWrapper<>(
                this.studentService.patch(id, patchDTO),
                true,
                "Student updated sucessfully").createResponse();
    }

    @PutMapping("/{id}")
    public ResponseEntity<ResponseWrapper<StudentResponseDTO>> put(
            @PathVariable UUID id,
            @Valid @RequestBody StudentCreateDTO dto){
        return new ResponseWrapper<>(
                this.studentService.put(id, dto),
                true,
                "Student updated successfully"
        ).createResponse();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ResponseWrapper<Void>> delete(@PathVariable UUID id){
        this.studentService.delete(id);
        return new ResponseWrapper<Void>(
                null,
                true,
                "Student deleted successfully"
        ).createResponse(HttpStatus.OK);
    }

}
