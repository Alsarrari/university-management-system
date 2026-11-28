package com.university.model.dto.request;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class StudentRequestDTO {
    @NotBlank(message = "the name must not null")
    @Size(min = 2, max =30 , message = "The name must be between 2 and 30 characters long.")
    private String name ;
    @NotNull(message = "Age is required")
    @Min(value = 18,message = "Age must be at least 18")
    @Max(value = 60,message = "the age is big")
    private Integer age ;
    @Email
    @NotBlank(message = "email is required")
    private String email;
    @NotNull(message = "Department ID is required")
    @Positive(message = "Department ID must be positive")
    private Integer departmentId;

}
