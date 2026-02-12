package com.leandro.academic.student.dto;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
public class StudentResponseDTO {
    private UUID id;
    private String firstName;
    private String lastName;
    private String email;
    private String dni;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
