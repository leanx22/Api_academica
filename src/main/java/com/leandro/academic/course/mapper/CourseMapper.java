package com.leandro.academic.course.mapper;

import com.leandro.academic.course.dto.CourseCreateDTO;
import com.leandro.academic.course.dto.CoursePatchDTO;
import com.leandro.academic.course.dto.CourseResponseDTO;
import com.leandro.academic.course.entity.Course;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(
        componentModel = "spring",
        nullValuePropertyMappingStrategy =
                NullValuePropertyMappingStrategy.IGNORE
)
public interface CourseMapper {

    public CourseResponseDTO toResponseDTO(Course course);

    @Mapping(target = "id", ignore = true)
    public Course toEntity(CourseCreateDTO dto);

    @Mapping(target = "id", ignore = true)
    public void patch(CoursePatchDTO patchDTO, @MappingTarget Course course);
}
