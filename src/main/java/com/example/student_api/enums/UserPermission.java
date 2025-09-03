package com.example.student_api.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public enum UserPermission {
    STUDENT_READ("student:read"),
    STUDENT_WRITE("student:write"),
    STUDENT_UPDATE("student:update"),
    STUDENT_DELETE("student:delete");

    @Getter
    private final String userPermission;
}
