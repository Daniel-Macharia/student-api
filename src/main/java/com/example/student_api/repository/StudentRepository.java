package com.example.student_api.repository;

import com.example.student_api.enums.StudentClass;
import com.example.student_api.enums.UserRole;
import com.example.student_api.models.Student;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.NativeQuery;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.List;
import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

    @NativeQuery(
            value = "SELECT * FROM student"
    )
    List<Student> getAllStudents();

    @NativeQuery(
            value = "SELECT * FROM student " +
                    "WHERE student_class = :studentClass"
    )
    List<Student> getAllStudentsForClass(@Param("studentClass") String studentClass);

    @NativeQuery(
            value = "SELECT * FROM student " +
                    "WHERE student_id = :studentId"
    )
    Student getStudentById(@Param("studentId") Long studentId);

    @NativeQuery(
            value = "SELECT * FROM student " +
                    "WHERE first_name = :firstName"
    )
    Student getStudentByFirstName(@Param("firstName") String firstName);

    @Transactional
    @Modifying
    @NativeQuery(
            value = "INSERT INTO student (first_name, last_name, " +
                    "date_of_birth, score, student_class, student_status, " +
                    "student_passport_photo, student_id_front_photo, " +
                    "student_id_back_photo, student_role ) " +
                    "VALUES( :firstName, :lastName, :dateOfBirth, :score, " +
                    ":studentClass, :studentStatus, :studentPassportPhoto, " +
                    ":studentFrontIDPhoto, :studentBackIDPhoto, :studentRole )"
    )
    int createStudent(@Param("firstName") String firstName,
                      @Param("lastName") String lastName,
                      @Param("dateOfBirth") Date dateOfBirth,
                      @Param("score") int score,
                      @Param("studentClass") String studentClass,
                      @Param("studentStatus") String studentStatus,
                      @Param("studentPassportPhoto") String studentPassportPhoto,
                      @Param("studentFrontIDPhoto") String studentFrontIDPhoto,
                      @Param("studentBackIDPhoto") String studentBackIDPhoto,
                      @Param("studentRole") String studentRole);

    @Transactional
    @Modifying
    @NativeQuery(
            value = "UPDATE student " +
                    "SET student_status = :newStudentStatus " +
                    "WHERE student_id = :studentID"
    )
    int deleteStudent(@Param("newStudentStatus") String newStudentStatus,
                      @Param("studentID") Long studentID);


    Optional<Student> findByUserRole(UserRole userRole);
}
