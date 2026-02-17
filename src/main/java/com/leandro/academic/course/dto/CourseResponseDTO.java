package com.leandro.academic.course.dto;

import lombok.Data;

@Data
public class CourseResponseDTO {
    private Integer id;
    private String name;
    private String description;
    private Boolean active;
}
