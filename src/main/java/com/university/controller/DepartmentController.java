package com.university.controller;

import com.university.api.ApiResponse;
import com.university.model.entity.Department;
import com.university.service.DepartmentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/departments")
@RequiredArgsConstructor
public class DepartmentController {
    private final DepartmentService departmentService;

    @PostMapping("/add")
    public ResponseEntity<ApiResponse> addDepartment(@Valid @RequestBody Department department){
        Department addDepartment=departmentService.addDepartment(department);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ApiResponse("Department added successfully",addDepartment));
    }
    @GetMapping("/get-by-id/{id}")
    public ResponseEntity<ApiResponse> getDepartmentById(@PathVariable Integer id){
        Department departmentId=departmentService.getDepartmentById(id);
        return ResponseEntity.status(HttpStatus.OK)
                .body(new ApiResponse("Department retrieved successfully",departmentId));
    }
    @GetMapping("/get-all")
    public ResponseEntity<ApiResponse> getAllDepartments(){
        List<Department> getDepartments=departmentService.getAllDepartments();
        return ResponseEntity.status(HttpStatus.OK)
                .body(new ApiResponse("Department retrieved successfully",getDepartments));
    }
    @PutMapping("/update/{id}")
    public ResponseEntity<ApiResponse> updateDepartment(@PathVariable Integer id,
                                                           @Valid @RequestBody Department department){
        Department updatedepartment=departmentService.updateDepartment(id, department);
        return ResponseEntity.status(HttpStatus.OK)
                .body(new ApiResponse("Department updated successfully",updatedepartment));
    }
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<ApiResponse> deleteDepartment(@PathVariable Integer id){
        departmentService.deleteDepartment(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT)
                .body(new ApiResponse("Department deleted successfully",null));
    }
    @GetMapping("/{id}/students")
    public ResponseEntity<ApiResponse> findDepartmentWithStudents(@PathVariable Integer id){
        Department department = departmentService.findDepartmentWithStudents(id);
        return ResponseEntity.ok(new ApiResponse("Department retrieved successfully",department));
    }

}
