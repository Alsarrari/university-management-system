package com.university.model.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "students")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @NotBlank(message = "the name must nut null")
    @Size(min = 2, max =30 , message = "The name must be between 2 and 30 characters long.")
    private String name;
    @ManyToOne(fetch = FetchType.LAZY)
    @JsonBackReference("department-students")
    @JoinColumn(name = "department_id")
    private Department department;
    @NotNull(message = "the age must nut null")
    @Min(value = 18,message = "the age is small")
    @Max(value = 60,message = "the age is big")
    private Integer age;
    @Email
    @NotBlank
    @Column(unique = true)
    private String email;
    @Valid
    @OneToOne(mappedBy = "student" , cascade = CascadeType.PERSIST)
    @JsonManagedReference("student-card")
    private StudentCard studentCard;


}
