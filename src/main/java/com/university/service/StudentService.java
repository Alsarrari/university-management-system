package com.university.service;

import com.university.exception.BadRequestException;
import com.university.exception.DuplicateEmailException;
import com.university.exception.ResourceNotFoundException;
import com.university.model.dto.request.StudentRequestDTO;
import com.university.model.dto.response.StudentResponseDTO;
import com.university.model.entity.Department;
import com.university.model.entity.Student;
import com.university.model.entity.StudentCard;
import com.university.model.mapper.StudentMapper;
import com.university.repository.DepartmentRepo;
import com.university.repository.StudentCardRepo;
import com.university.repository.StudentRepo;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentService {
    private final StudentRepo studentRepo;
    private final DepartmentRepo departmentRepo;
    private final StudentCardRepo studentCardRepo;
    private final StudentMapper studentMapper;

    public Student addStudent(Student student) {

        if (student.getDepartment() == null) {
            throw new BadRequestException("Department is required");
        }

        Integer departmentId = student.getDepartment().getId();

        Department department = departmentRepo.findById(departmentId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Department not found"));

        if (studentRepo.existsByEmail(student.getEmail())) {
            throw new DuplicateEmailException("Email already exists");
        }

        student.setDepartment(department);
        if (student.getStudentCard()==null){
            throw new BadRequestException("StudentCard is required");
        }
        StudentCard card=student.getStudentCard();
        card.setStudent(student);

        student.setStudentCard(card);
        return studentRepo.save(student);
    }
    public Student getStudentById(Integer id ){
        return studentRepo.findById(id)
                 .orElseThrow(()->new ResourceNotFoundException("the student not found"));

    }
    public List<Student> getAllStudents(){
        return studentRepo.findAll();
    }
    public Student updateStudent(Integer id, Student student) {

        // 1. Find student
        Student student1 = studentRepo.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Student not found"));

        // 2. Check department
        if (student.getDepartment() == null ||
                student.getDepartment().getId() == null) {
            throw new BadRequestException("Department is required");
        }

        // 3. Check department
        if (!departmentRepo.existsById(student.getDepartment().getId())) {
            throw new ResourceNotFoundException("Department not found");
        }

        // 4. Check  email
        if (!student1.getEmail().equals(student.getEmail())
                && studentRepo.existsByEmail(student.getEmail())) {
            throw new DuplicateEmailException("Email already exists");
        }

        // 5. Update student
        student1.setName(student.getName());
        student1.setAge(student.getAge());
        student1.setEmail(student.getEmail());
        student1.setDepartment(student.getDepartment());

        // 6. Save
        return studentRepo.save(student1);
    }
    public void deleteStudent(Integer id){
        studentRepo.findById(id)
                        .orElseThrow(()->new ResourceNotFoundException("the student not found"));
          studentRepo.deleteById(id);

    }
    @Transactional
    public Student addStudentWithCard(Student student, String cardNumber) {

       // check by department
        if (student.getDepartment() == null ||
                student.getDepartment().getId() == null) {
            throw new BadRequestException("Department is required");
        }

        if (!departmentRepo.existsById(student.getDepartment().getId())) {
            throw new ResourceNotFoundException("Department not found");
        }

        // check by email
        if (studentRepo.existsByEmail(student.getEmail())) {
            throw new DuplicateEmailException("Email already exists");
        }

        // save student
        Student savedStudent = studentRepo.save(student);

        // create card and by student
        StudentCard card = new StudentCard();
        card.setCardNumber(cardNumber);
        card.setStudent(savedStudent);

        // save card
        studentCardRepo.save(card);

        return savedStudent;
    }
    public StudentResponseDTO addStudentRequestDTO(StudentRequestDTO studentRequestDTO) {
        Department department = departmentRepo.findById(studentRequestDTO.getDepartmentId())
                .orElseThrow(() -> new ResourceNotFoundException("Department not found"));

        if (studentRepo.existsByEmail(studentRequestDTO.getEmail())) {
            throw new DuplicateEmailException(("Email already exists"));
        }
        Student student = studentMapper.toEntity(studentRequestDTO);
        student.setDepartment(department);
        Student saveStudent = studentRepo.save(student);

        return studentMapper.toResponse(saveStudent);

    }
    @Transactional
    public StudentResponseDTO updateStudentByDTO(StudentRequestDTO studentRequestDTO,
                                      Integer id){

       Student student= studentRepo.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("student not found"));
        if (studentRepo.existsByEmailAndIdNot(
                studentRequestDTO.getEmail(), id)) {
            throw new DuplicateEmailException("Email already exists");
        }
       Department department = departmentRepo.findById(studentRequestDTO.getDepartmentId())
               .orElseThrow(()-> new ResourceNotFoundException("department not found"));
        studentMapper.updateEntity(studentRequestDTO,student);
        student.setDepartment(department);
        Student saveStudent= studentRepo.save(student);
        return studentMapper.toResponse(saveStudent);
    }
    @Transactional
    public StudentResponseDTO getStudentByIdDTO(Integer id){
        Student student = studentRepo.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("student not found"));
       return studentMapper.toResponse(student);
    }
    @Transactional
    public List<StudentResponseDTO> getAllStudentsDTO(){
       List<Student> studentAll= studentRepo.findAll();
       return studentMapper.getAllMapper(studentAll);

    }

    }


