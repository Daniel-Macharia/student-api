package com.example.student_api.service;

import com.example.student_api.enums.StudentClass;
import com.example.student_api.enums.StudentStatus;
import com.example.student_api.models.Student;
import com.example.student_api.repository.StudentRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class StudentServiceTest {

    @Autowired
    private StudentRepository studentRepository;

    @Test
    void getAllStudents() {
        List<Student> students = studentRepository.getAllStudents();

        for( Student student : students )
        {
            System.out.println("student = " + student.toString() );
        }
    }

    @Test
    void getAllStudentsForClass() {
        String studentClass = StudentClass.CLASS_ONE.name();

        List<Student> students = studentRepository.getAllStudentsForClass(studentClass);

        for( Student student : students )
        {
            System.out.println("student = " + student.toString());
        }
    }

    @Test
    void getStudentById() {
        Student student = studentRepository.getStudentById(3L);

        System.out.println("student = " + student.toString());
    }

    @Test
    void createStudent() {
    }

    @Test
    void deleteStudent() {
        Long studentID = 3L;
        String newStudentStatus = StudentStatus.DELETED.name();

        int rows = studentRepository.deleteStudent( newStudentStatus, studentID);

        System.out.println("rows = " + rows);
    }
}