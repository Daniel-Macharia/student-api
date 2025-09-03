package com.example.student_api.service;

import com.example.student_api.dto.CustomUserDetails;
import com.example.student_api.models.Student;
import com.example.student_api.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;

import java.util.Objects;

@Component
public class CustomUserDetailsService implements org.springframework.security.core.userdetails.UserDetailsService {
    @Autowired
    private StudentRepository studentRepository;

    @Override
    public CustomUserDetails loadUserByUsername(String firstName) throws UsernameNotFoundException {
        Student student = studentRepository.getStudentByFirstName(firstName);

        if (Objects.isNull(student)) {
            throw new UsernameNotFoundException("user " + firstName + " not found");
        }

        return new CustomUserDetails(student);
    }
}
