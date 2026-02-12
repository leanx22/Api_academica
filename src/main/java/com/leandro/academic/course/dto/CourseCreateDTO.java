package com.leandro.academic.course.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class CourseCreateDTO {
    @NotBlank
    @Size(min = 3, max = 45)
    private String name;

    @Size(max = 172)
    private String description;

    @NotNull
    private Boolean active;
}
