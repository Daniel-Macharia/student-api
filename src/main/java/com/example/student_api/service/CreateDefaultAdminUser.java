package com.example.student_api.service;

import com.example.student_api.enums.StudentClass;
import com.example.student_api.enums.StudentStatus;
import com.example.student_api.enums.UserRole;
import com.example.student_api.models.Student;
import com.example.student_api.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Date;

@Component
public class CreateDefaultAdminUser implements CommandLineRunner {

    @Autowired
    private StudentRepository repository;

    @Override
    public void run( String... args )
    {
        boolean adminStudentExists = repository.findByUserRole(UserRole.ADMIN) //only one admin may be available;
                .isPresent();

        if( !adminStudentExists )//if no admin student exists, create one with admin as both username and password
        {
            repository.save(
                    Student.builder()
                            .firstName("admin")
                            .lastName("admin")
                            .dateOfBirth(new Date())
                            .studentClass(StudentClass.CLASS_ONE)
                            .studentStatus(StudentStatus.ACTIVE)
                            .userRole(UserRole.ADMIN)
                            .score(0)
                            .studentPassportPhoto("")
                            .studentIDFrontPhoto("")
                            .studentIDBackPhoto("")
                            .build()
            );
        }
    }
}
