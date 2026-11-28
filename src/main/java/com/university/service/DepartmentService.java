package com.university.service;
import com.university.exception.ConflictException;
import com.university.exception.ResourceNotFoundException;
import com.university.model.entity.Department;
import com.university.repository.DepartmentRepo;
import com.university.repository.StudentRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DepartmentService {
    private final DepartmentRepo departmentRepo;
    private final StudentRepo studentRepo;

    public Department addDepartment(Department department) {
        return departmentRepo.save(department);
    }

    public Department getDepartmentById(Integer id) {

        return departmentRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Department not found"));
    }

    public List<Department> getAllDepartments() {
        return departmentRepo.findAll();
    }

    public Department updateDepartment(Integer id, Department department) {
        Department department1 = departmentRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Department not found"));
        department1.setName(department.getName());
        return departmentRepo.save(department1);
    }

    public void deleteDepartment(Integer id) {
        departmentRepo.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("Department not found"));
        if (studentRepo.existsByDepartmentId(id)) {
            throw new ConflictException("Cannot delete department because it has students");
        }

        departmentRepo.deleteById(id);
    }
    @Transactional(readOnly = true)
    public Department findDepartmentWithStudents(Integer id) {
        return departmentRepo.findWithStudentsById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Department not found"));
    }
}
