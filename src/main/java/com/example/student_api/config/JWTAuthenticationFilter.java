package com.example.student_api.config;

import com.example.student_api.dto.CustomUserDetails;
import com.example.student_api.service.CustomUserDetailsService;
import com.example.student_api.service.JWTService;
import io.jsonwebtoken.JwtException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class JWTAuthenticationFilter extends OncePerRequestFilter {
    @Autowired
    private JWTService jwtService;

    @Autowired
    private CustomUserDetailsService userDetailsService;

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain)
            throws ServletException, IOException {

        try
        {
            final String authHeader = request.getHeader("Authorization");

            if( authHeader == null || !authHeader.startsWith("Bearer") )
            {
                filterChain.doFilter(request, response);
                return;
            }

            String jwt = authHeader.substring(7);
            String username = jwtService.extractUsername(jwt);

            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

            if( username != null && authentication == null )
            {
                CustomUserDetails user = userDetailsService.loadUserByUsername(username);

                //if( jwtService.isTokenValid( jwt, user ) ) //no need to verify username since it already
                //                                              exists in the database i.e the username in
                //                                              the JWT was found in the  database
                if( !jwtService.isTokenExpired(jwt))
                {
                    UsernamePasswordAuthenticationToken authenticationToken = new UsernamePasswordAuthenticationToken(
                            user,
                            null,
                            user.getAuthorities()
                    );

                    System.out.println("Name: " + user.getUsername() +
                            "Role: " + user.getAuthorities());

                    authenticationToken.setDetails(
                            new WebAuthenticationDetailsSource()
                                    .buildDetails(request)
                    );

                    SecurityContextHolder.getContext().setAuthentication( authenticationToken );
                }
            }

            filterChain.doFilter( request, response );
        }catch( JwtException e )
        {
            filterChain.doFilter( request, response );
        }
    }
}
