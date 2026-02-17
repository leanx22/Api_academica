package com.leandro.academic.student.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class StudentResponseDTO {
    private UUID id;
    private String firstName;
    private String lastName;
    private String email;
    private String dni;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
