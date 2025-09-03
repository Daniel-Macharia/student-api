package com.example.student_api.dto;

import com.example.student_api.enums.StudentClass;
import com.example.student_api.enums.StudentStatus;
import jakarta.persistence.Column;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.Date;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
public class StudentDto {
    private String firstName;
    private String lastName;
    private int score;
    private Date dateOfBirth;

    private StudentClass studentClass;
    private StudentStatus studentStatus;

    private String studentPassportPhoto;
    private String studentIDFrontPhoto;
    private String studentIDBackPhoto;
}
