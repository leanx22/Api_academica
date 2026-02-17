package com.leandro.academic.Enrollment.mapper;

import com.leandro.academic.Enrollment.dto.EnrollmentCreateDTO;
import com.leandro.academic.Enrollment.dto.EnrollmentPatchDTO;
import com.leandro.academic.Enrollment.dto.EnrollmentResponseDTO;
import com.leandro.academic.Enrollment.entity.Enrollment;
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

    public EnrollmentResponseDTO toResponseDTO(Enrollment enrollment);

    @Mapping(target="id", ignore=true)
    public Enrollment toEntity(EnrollmentCreateDTO enrollmentCreateDTO);

    @Mapping(target = "id", ignore = true)
    public void patch(EnrollmentPatchDTO patchDTO, @MappingTarget Enrollment enrollment);
}
