package com.university.model.mapper;

import com.university.model.dto.request.StudentRequestDTO;
import com.university.model.dto.response.StudentResponseDTO;
import com.university.model.entity.Student;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import java.util.List;


@Mapper(componentModel = "spring")
public interface StudentMapper {

    @Mapping(source = "department.name" , target = "departmentName")
     StudentResponseDTO toResponse(Student student);
    Student toEntity(StudentRequestDTO studentRequestDTO);
    @Mapping(target = "department",ignore = true )
     void updateEntity(StudentRequestDTO studentRequestDTO,
                              @MappingTarget Student student);

     List<StudentResponseDTO> getAllMapper(List<Student> studentList);
}