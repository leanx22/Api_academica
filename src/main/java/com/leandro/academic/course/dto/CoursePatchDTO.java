package com.leandro.academic.course.dto;

import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class CoursePatchDTO {
    @Size(min = 3, max = 45)
    private String name;

    @Size(max = 172)
    private String description;

    private Boolean active;
}
