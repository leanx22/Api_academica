package com.leandro.academic.student.mapper;

import com.leandro.academic.student.dto.StudentCreateDTO;
import com.leandro.academic.student.dto.StudentPatchDTO;
import com.leandro.academic.student.dto.StudentResponseDTO;
import com.leandro.academic.student.entity.Student;
import org.mapstruct.*;

@Mapper(
        componentModel = "spring",
        nullValuePropertyMappingStrategy =
                NullValuePropertyMappingStrategy.IGNORE
)
public interface StudentMapper {
    public StudentResponseDTO toResponseDTO(Student student);

    @Mapping(target="id", ignore=true)
    public Student toEntity(StudentCreateDTO studentCreateDTO);

    @Mapping(target = "id", ignore = true)
    public void patch(StudentPatchDTO patchDTO, @MappingTarget Student student);
}
