package com.example.student_api.controllers;

import com.example.student_api.dto.CustomUserDetails;
import com.example.student_api.dto.UserLoginDto;
import com.example.student_api.service.CustomUserDetailsService;
import com.example.student_api.service.JWTService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/login")
@Tag(name = "Login API endpoint", description = "allow clients to login to the application, to allow them access to other endpoints")
public class LoginController {
    @Autowired
    private CustomUserDetailsService userService;

    @Autowired
    private JWTService jwtService;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private BCryptPasswordEncoder bCryptPasswordEncoder;

    @PostMapping
    @Operation(summary = "allow client login", description = "accepts client username and password, validates them and generates a JWT when the credentials are valid")
    public String login(@RequestBody UserLoginDto userLoginDTO)
    {
        try{
            Authentication auth = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            userLoginDTO.getUsername(),
                            userLoginDTO.getPassword()
                    )
            );

            CustomUserDetails user = userService.loadUserByUsername(userLoginDTO.getUsername() );

            String jwt = jwtService.generateToken(user);

            if( auth.isAuthenticated() )
            {
                return "{\"status\":\"success\"," +
                        "\"token\":\"" + jwt + "\"}";
            }
            else{
                return "{\"status\":\"failed\"," +
                        "\"reason\":\"Invalid username or password\"}";
            }

        }catch ( Exception e )
        {
            return "{\"status\":\"failed\"\n" +
                    "\"reason\":\"" + e.getMessage() + "\"}";
        }
    }
}
