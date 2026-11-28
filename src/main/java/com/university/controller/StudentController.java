package com.university.controller;

import com.university.api.ApiResponse;
import com.university.model.dto.request.StudentRequestDTO;
import com.university.model.dto.response.StudentResponseDTO;
import com.university.model.entity.Student;
import com.university.service.StudentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tools.jackson.databind.ObjectMapper;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/students")
@RequiredArgsConstructor
public class StudentController {
    private final StudentService studentService;
    @PostMapping("/add")
    public ResponseEntity<ApiResponse> addStudent(@Valid @RequestBody Student student){
       Student addStudent=  studentService.addStudent(student);
         return ResponseEntity.status(HttpStatus.CREATED)
                 .body(new ApiResponse("Student added successfully",addStudent));
    }
    @GetMapping("/get-by-id/{id}")
    public ResponseEntity<ApiResponse> getStudentById(@PathVariable Integer id){
       Student studentId=  studentService.getStudentById(id);
         return ResponseEntity.status(HttpStatus.OK)
                 .body(new ApiResponse("\tStudent retrieved successfully",studentId));
    }
    @GetMapping("/get-all-students")
    public ResponseEntity<ApiResponse> getAllStudents(){
        List<Student> students=studentService.getAllStudents();

         return ResponseEntity.status(HttpStatus.OK)
                 .body(new ApiResponse("Students retrieved successfully",students));
    }
    @PutMapping("/update/{id}")
    public ResponseEntity<ApiResponse> updateStudent(@PathVariable Integer id,
                                @Valid @RequestBody Student student){
       Student updateStudent=  studentService.updateStudent(id, student);
       return ResponseEntity.status(HttpStatus.OK)
               .body(new ApiResponse("student updated successfully",updateStudent));

    }
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<ApiResponse> deleteStudentById(@PathVariable Integer id){
     studentService.deleteStudent(id);

       return ResponseEntity.status(HttpStatus.OK)
               .body(new ApiResponse("student deleted successfully",null));
    }
    @PostMapping("/add-with-card")
    public ResponseEntity<ApiResponse> addStudentWithCard(
            @RequestBody Map<String, Object> request) {

        Student student = new ObjectMapper().convertValue(
                request.get("student"), Student.class
        );

        String cardNumber = (String) request.get("cardNumber");

        Student savedStudent =
                studentService.addStudentWithCard(student, cardNumber);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ApiResponse("Student and card created successfully", savedStudent));
    }
    @PostMapping("/add-dto")
    public ResponseEntity<ApiResponse> addStudentRequestDTO (@Valid @RequestBody StudentRequestDTO studentRequestDTO){
        StudentResponseDTO addStudent = studentService.addStudentRequestDTO(studentRequestDTO);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ApiResponse("Student added successfully" , addStudent));
    }
    @PutMapping("/update-dto/{id}")
    public ResponseEntity<ApiResponse> updateStudentByDTO(@RequestBody @Valid StudentRequestDTO studentRequestDTO,
                                                          @PathVariable Integer id){
        StudentResponseDTO updateStudentDTO=studentService.updateStudentByDTO(studentRequestDTO, id);
        return ResponseEntity.status(HttpStatus.OK)
                .body(new ApiResponse("Student updated successfully",updateStudentDTO));

    }
    @GetMapping("/get-id-dto/{id}")
    public ResponseEntity<ApiResponse> getStudentByIdDTO(@PathVariable Integer id){
        StudentResponseDTO getId=studentService.getStudentByIdDTO(id);
        return ResponseEntity.ok()
                .body(new ApiResponse("student successfully",getId));
    }
    @GetMapping("/get-all-dto")
    public ResponseEntity<ApiResponse> getAllStudentsDTO(){
        List<StudentResponseDTO> students=studentService.getAllStudentsDTO();
        return ResponseEntity.ok()
                .body(new ApiResponse("\tStudent retrieved successfully",students));
    }

}