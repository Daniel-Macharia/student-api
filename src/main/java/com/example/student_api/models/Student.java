package com.example.student_api.models;

import com.example.student_api.enums.StudentClass;
import com.example.student_api.enums.StudentStatus;
import com.example.student_api.enums.UserRole;
import jakarta.persistence.*;
import lombok.*;

import java.util.Date;

@Entity
@Table
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "student_id")
    private Long studentId;

    @Column(name = "first_name")
    private String firstName;
    @Column(name = "last_name")
    private String lastName;
    @Column(name = "score")
    private int score;
    @Column( name = "date_of_birth" )
    private Date dateOfBirth;

    @Enumerated(EnumType.STRING)
    @Column( name = "student_class" )
    private StudentClass studentClass;
    @Enumerated(EnumType.STRING)
    @Column( name = "student_status" )
    private StudentStatus studentStatus;


    @Enumerated(EnumType.STRING)
    @Column( name = "student_role" )
    private UserRole userRole;

    @Column( name = "student_passport_photo" )
    private String studentPassportPhoto;
    @Column( name = "student_id_front_photo" )
    private String studentIDFrontPhoto;
    @Column( name = "student_id_back_photo" )
    private String studentIDBackPhoto;

};
