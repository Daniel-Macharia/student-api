package com.example.student_api.dto;

import com.example.student_api.enums.StudentClass;
import com.example.student_api.enums.StudentStatus;
import lombok.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.Date;

@Builder
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class CreateStudentDto {
    private Long studentId;
    private String firstName;
    private String lastName;
    private int score;
    private Date dateOfBirth;

    private StudentClass studentClass;
    private StudentStatus studentStatus;

    private MultipartFile studentPassportPhoto;
    private MultipartFile studentIDFrontPhoto;
    private MultipartFile studentIDBackPhoto;


    @Override
    public String toString()
    {
        return new StringBuilder(firstName).append("\n")
                .append(lastName).append("\n")
                .append(score).append("\n")
                .append(dateOfBirth).append("\n")
                .append(studentClass).append("\n")
                .append(studentStatus).append("\n")
                .append(studentPassportPhoto.getName()).append("\n")
                .append(studentIDFrontPhoto.getName()).append("\n")
                .append(studentIDBackPhoto.getName()).append("\n")
                .toString();
    }
}
