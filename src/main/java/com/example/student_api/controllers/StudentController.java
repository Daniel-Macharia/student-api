package com.example.student_api.controllers;

import com.example.student_api.dto.CreateStudentDto;
import com.example.student_api.dto.StudentClassDto;
import com.example.student_api.dto.StudentDto;
import com.example.student_api.dto.UpdateStudentStatusDto;
import com.example.student_api.enums.StudentClass;
import com.example.student_api.enums.StudentStatus;
import com.example.student_api.models.Student;
import com.example.student_api.service.StudentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;

@RestController
@RequestMapping("api/v1/student")
@Tag( name = "student API allowing CRUD operations.", description = "secured API endpoint to allow CRUD operations on the student entity. only accessible by a valid JWT")
public class StudentController {

    @Value("${upload.dir}")
    private String uploadDir;

    @Value("${image-web-access-url}")
    private String imageWebAccessUrl;

    @Autowired
    private StudentService studentService;

    @GetMapping("/get")
    @Operation( summary = "fetch the list of all available students.", description = "fetch and return a list of all available students")
    private List<Student> getAllStudents()
    {
        return studentService.getAllStudents();
    }

    @GetMapping("/get/{studentId}")
    @Operation( summary = "fetch specific student data", description = "fetch data specific student, as by the given student ID")
    private Student getStudentById( @PathVariable("studentId") Long studentId)
    {
        return studentService.getStudentById(studentId);
    }

    @GetMapping("/get-for-class/{studentClass}")
    @Operation( summary = "get students for a specific class.", description = "fetch students belonging to a specified class")
    private List<Student> getAllStudentsForClass(
            @PathVariable("studentClass")StudentClass studentClass)
    {
        return studentService.getAllStudentsForClass(studentClass);
    }

    @PostMapping("/create")
    @Operation( summary = "add new students", description = "create new student. Add all their data.")
    private ResponseEntity<String> createStudent(@ModelAttribute CreateStudentDto studentData)
    {
        try{
            String passportPhotoUploadPath = saveFile(studentData.getStudentPassportPhoto());
            String idFrontUploadPath = saveFile(studentData.getStudentIDFrontPhoto());
            String idBackUploadPath = saveFile(studentData.getStudentIDBackPhoto());

            System.out.println(studentData.toString());

            Student student = Student.builder()
                    .firstName(studentData.getFirstName())
                    .lastName(studentData.getLastName())
                    .score(studentData.getScore())
                    .dateOfBirth(studentData.getDateOfBirth())
                    .studentClass(studentData.getStudentClass())
                    .studentStatus(StudentStatus.ACTIVE)
                    .studentPassportPhoto(passportPhotoUploadPath)
                    .studentIDFrontPhoto(idFrontUploadPath)
                    .studentIDBackPhoto(idBackUploadPath)
                    .build();

            studentService.createStudent(student);

            return ResponseEntity.ok("Student saved successfully!");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error: " + e.getMessage() );
        }
    }


    @PostMapping("/update")
    @Operation( summary = "update student data", description = "update data of already existing students")
    private ResponseEntity<String> updateStudent(@ModelAttribute CreateStudentDto studentData)
    {
        try{
            String passportPhotoUploadPath = saveFile(studentData.getStudentPassportPhoto());
            String idFrontUploadPath = saveFile(studentData.getStudentIDFrontPhoto());
            String idBackUploadPath = saveFile(studentData.getStudentIDBackPhoto());

            System.out.println(studentData.toString());

            Student student = Student.builder()
                    .studentId(studentData.getStudentId())
                    .firstName(studentData.getFirstName())
                    .lastName(studentData.getLastName())
                    .score(studentData.getScore())
                    .dateOfBirth(studentData.getDateOfBirth())
                    .studentClass(studentData.getStudentClass())
                    .studentStatus(StudentStatus.ACTIVE)
                    .studentPassportPhoto(passportPhotoUploadPath)
                    .studentIDFrontPhoto(idFrontUploadPath)
                    .studentIDBackPhoto(idBackUploadPath)
                    .build();

            studentService.updateStudent(student);

            return ResponseEntity.ok("Student saved successfully!");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error: " + e.getMessage() );
        }
    }

    @DeleteMapping("/delete/{studentId}")
    @Operation( summary = "delete a student", description = "delete existing student data." +
            " Only by changing their status to deleted." +
            " No data is actually removed from the database")
    private int deleteStudent(@PathVariable Long studentId)
    {
        return studentService.deleteStudent(UpdateStudentStatusDto.builder()
                        .studentId(studentId)
                        .newStudentStatus(StudentStatus.DELETED)
                .build());
    }

    private String saveFile(MultipartFile file) throws IOException
    {
        if( file == null || file.isEmpty() )
        {
            return null;
        }

        String fileName = UUID.randomUUID() + "_" + file.getOriginalFilename();
        Path path = Paths.get(uploadDir, fileName);

        Files.copy(file.getInputStream(), path, StandardCopyOption.REPLACE_EXISTING);
        System.out.println("Finished uploading file");

        return imageWebAccessUrl + fileName;//path.toString();
    }


    @GetMapping("/classes")
    @Operation( summary = "fetch available student classes", description = "return a list of available student classes")
    public List<StudentClassDto> getStudentClasses()
    {
        return Arrays.stream(StudentClass.values()).map(value -> StudentClassDto.builder()
                .name(value.name())
                .definition(value.getDefinition())
                .build()
        ).collect(Collectors.toList());
    }
}
