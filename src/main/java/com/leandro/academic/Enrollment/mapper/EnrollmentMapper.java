package com.leandro.academic.Enrollment.mapper;

import com.leandro.academic.Enrollment.dto.EnrollmentCreateDTO;
import com.leandro.academic.Enrollment.dto.EnrollmentPatchDTO;
import com.leandro.academic.Enrollment.dto.EnrollmentResponseDTO;
import com.leandro.academic.Enrollment.entity.Enrollment;
import com.leandro.academic.student.entity.Student;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(
        componentModel = "spring",
        nullValuePropertyMappingStrategy =
                NullValuePropertyMappingStrategy.IGNORE
)
public interface EnrollmentMapper {

    @Mapping(target="studentId", source="student.id")
    @Mapping(target="courseId", source="course.id")
    @Mapping(target="courseName", source="course.name")
    @Mapping(target="studentFullName", expression="java(mapStudentName(enrollment.getStudent()))")
    EnrollmentResponseDTO toResponseDTO(Enrollment enrollment);

    default String mapStudentName(Student student) {
        if (student == null) return null;
        return student.getFirstName() + " " + student.getLastName();
    }

    @Mapping(target="id", ignore=true)
    Enrollment toEntity(EnrollmentCreateDTO enrollmentCreateDTO);

    @Mapping(target = "id", ignore = true)
    void patch(EnrollmentPatchDTO patchDTO, @MappingTarget Enrollment enrollment);
}
