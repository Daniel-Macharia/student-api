package com.example.student_api.dto;

import com.example.student_api.enums.StudentStatus;
import lombok.*;

@Builder
@NoArgsConstructor
@AllArgsConstructor
@Data
@Getter
public class UpdateStudentStatusDto {
    private Long studentId;
    private StudentStatus newStudentStatus;
};
