package com.example.student_api.dto;

import com.example.student_api.models.Student;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;

public class CustomUserDetails  implements UserDetails {

        private Student student;

        public CustomUserDetails( Student student )
        {
            this.student = student;
        }

        @Override
        public Collection<? extends GrantedAuthority> getAuthorities() {
            return student.getUserRole().getAuthorities();
            //return Collections.singleton( new SimpleGrantedAuthority("ROLE_" + user.getUserRole().name() ) ); //include 'ROLE_' prefix for role-based access control
        }

        @Override
        public String getPassword() {
            return student.getLastName();
        }

        @Override
        public String getUsername() {
            return student.getFirstName();
        }

        @Override
        public boolean isAccountNonExpired() {
            return true;
        }

        @Override
        public boolean isAccountNonLocked() {
            return true;
        }

        @Override
        public boolean isCredentialsNonExpired() {
            return true;
        }

        @Override
        public boolean isEnabled() {
            return true;
        }

}
