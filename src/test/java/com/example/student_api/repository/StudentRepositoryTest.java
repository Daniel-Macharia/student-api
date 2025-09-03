package com.example.student_api.repository;

import com.example.student_api.enums.StudentClass;
import com.example.student_api.enums.StudentStatus;
import com.example.student_api.enums.UserRole;
import com.example.student_api.models.Student;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Date;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class StudentRepositoryTest {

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
//        Student student = Student.builder()
//                .firstName()
//                .lastName()
//                .studentClass()
//                .score()
//                .studentPassportPhoto()
//                .studentFrontIDPhoto()
//                .studentBackIDPhoto()
//                .build();

        int rows = studentRepository.createStudent( "",
                "",
                new Date(),
                98,
                StudentClass.CLASS_ONE.name(),
                StudentStatus.ACTIVE.name(),
                "",
                "",
                "",
                UserRole.STUDENT.name());

        System.out.println("rows created = " + rows);
    }

    @Test
    void deleteStudent() {
        Long studentID = 3L;
        String newStudentStatus = StudentStatus.DELETED.name();
        
        int rows = studentRepository.deleteStudent( newStudentStatus, studentID);

        System.out.println("rows = " + rows);
    }
}