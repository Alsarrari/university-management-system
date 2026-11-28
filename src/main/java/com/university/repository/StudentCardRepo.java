package com.university.repository;

import com.university.model.entity.StudentCard;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentCardRepo extends JpaRepository<StudentCard,Integer> {
}
