package com.university.repository;

import com.university.model.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;


public interface StudentRepo extends JpaRepository<Student,Integer> {
    boolean existsByEmail(String email);
    boolean existsByDepartmentId(Integer departmentId);
    boolean existsByEmailAndIdNot(String email , Integer id);

}
