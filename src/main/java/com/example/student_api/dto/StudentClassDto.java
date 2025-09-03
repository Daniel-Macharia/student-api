package com.example.student_api.dto;

import lombok.*;

@Builder
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
public class StudentClassDto {
    String name;
    String definition;
}
