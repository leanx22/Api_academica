package com.leandro.academic.Enrollment.controller;

import com.leandro.academic.Enrollment.dto.EnrollmentCreateDTO;
import com.leandro.academic.Enrollment.dto.EnrollmentPatchDTO;
import com.leandro.academic.Enrollment.dto.EnrollmentResponseDTO;
import com.leandro.academic.Enrollment.service.EnrollmentService;
import com.leandro.academic.shared.model.ResponseWrapper;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/enrollments")
public class EnrollmentController {

    private final EnrollmentService enrollmentService;

    public EnrollmentController(EnrollmentService enrollmentService) {
        this.enrollmentService = enrollmentService;
    }

    @GetMapping
    public ResponseEntity<ResponseWrapper<Page<EnrollmentResponseDTO>>> findAll(
            @RequestParam(defaultValue="0") int page,
            @RequestParam(defaultValue="5") int size
    ) {
        Page<EnrollmentResponseDTO> results = this.enrollmentService.findAll(page, size);
        return new ResponseWrapper<>(
                results,
                true,
                "Enrollments retrieved successfully")
                .createResponse();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ResponseWrapper<EnrollmentResponseDTO>> findById(@PathVariable UUID id){
        return new ResponseWrapper<>(
                this.enrollmentService.findById(id),
                true,
                "Enrollment retrieved successfully"
        ).createResponse();
    }

    @PostMapping
    public ResponseEntity<ResponseWrapper<EnrollmentResponseDTO>> save(
            @RequestBody @Valid EnrollmentCreateDTO createDTO
            ){
        return new ResponseWrapper<>(
                this.enrollmentService.enroll(createDTO),
                true,
                "Enrollment created successfully"
        ).createResponse(HttpStatus.CREATED);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<ResponseWrapper<EnrollmentResponseDTO>> patch(
            @PathVariable UUID id,
            @RequestBody @Valid EnrollmentPatchDTO dto
    ){
        return new ResponseWrapper<>(
                this.enrollmentService.patch(id, dto),
                true,
                "Enrollment patched successfully"
        ).createResponse();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ResponseWrapper<Void>> delete(@PathVariable UUID id){
        this.enrollmentService.delete(id);
        return new ResponseWrapper<Void>(
                null,
                true,
                "Enrollment deleted successfully"
        ).createResponse(HttpStatus.OK);
    }
}
