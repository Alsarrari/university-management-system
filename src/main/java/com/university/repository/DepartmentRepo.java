package com.university.repository;
import com.university.model.entity.Department;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;


public interface DepartmentRepo extends JpaRepository<Department,Integer> {
    @EntityGraph(attributePaths = "students")
    Optional<Department> findWithStudentsById(Integer id);
}
