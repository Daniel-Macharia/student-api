package com.example.student_api.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.authority.SimpleGrantedAuthority;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import static com.example.student_api.enums.UserPermission.*;

@RequiredArgsConstructor
public enum UserRole {
    ADMIN(
            Set.of(
                    STUDENT_READ,
                    STUDENT_WRITE,
                    STUDENT_UPDATE,
                    STUDENT_DELETE
            )
    ),
    STUDENT(
            Set.of(
                    STUDENT_READ,
                    STUDENT_UPDATE
            )
    );


    @Getter
    private final Set<UserPermission> userPermissions;


    public List<SimpleGrantedAuthority> getAuthorities(){
        var authorities = getUserPermissions()
                .stream()
                .map( permission -> new SimpleGrantedAuthority(permission.getUserPermission()))
                .collect(Collectors.toList());

        authorities.add( new SimpleGrantedAuthority("ROLE_" + this.name() ) );

        return authorities;
    }
};
