package com.example.student_api.service;

import com.example.student_api.dto.UpdateStudentStatusDto;
import com.example.student_api.enums.StudentClass;
import com.example.student_api.enums.UserRole;
import com.example.student_api.models.Student;
import com.example.student_api.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    public List<Student> getAllStudents()
    {
        return studentRepository.getAllStudents();
    }

    public List<Student> getAllStudentsForClass(StudentClass studentClass)
    {
        return studentRepository.getAllStudentsForClass(studentClass.name());
    }

    public Student getStudentById(Long studentId)
    {
        return studentRepository.getStudentById(studentId);
    }

    public int createStudent(Student student) //create students with role STUDENT. Only One Admin is created.
    {
        return studentRepository.createStudent(
                student.getFirstName(),
                student.getLastName(),
                student.getDateOfBirth(),
                student.getScore(),
                student.getStudentClass().name(),
                student.getStudentStatus().name(),
                student.getStudentPassportPhoto(),
                student.getStudentIDFrontPhoto(),
                student.getStudentIDBackPhoto(),
                UserRole.STUDENT.name()
        );
    }

    public void updateStudent(Student student)
    {
        try{
            studentRepository.findById(student.getStudentId())
                    .map(existing -> {
                        existing.setFirstName(student.getFirstName());
                        existing.setLastName(student.getLastName());
                        existing.setDateOfBirth(student.getDateOfBirth());
                        existing.setScore(student.getScore());
                        existing.setStudentClass(student.getStudentClass());
                        existing.setStudentStatus(student.getStudentStatus());
                        existing.setStudentPassportPhoto(student.getStudentPassportPhoto());
                        existing.setStudentIDFrontPhoto(student.getStudentIDFrontPhoto());
                        existing.setStudentIDBackPhoto(student.getStudentIDBackPhoto());

                        return studentRepository.save(existing);
                    });
            //.orElseThrow("Failed to update student");
        } catch (Exception e) {
            System.out.println("e = " + e.getMessage());
        }
    }

    public int deleteStudent(UpdateStudentStatusDto updateStudentStatusDto)
    {
        return studentRepository.deleteStudent(updateStudentStatusDto.getNewStudentStatus().name(),
                updateStudentStatusDto.getStudentId());
    }
}
