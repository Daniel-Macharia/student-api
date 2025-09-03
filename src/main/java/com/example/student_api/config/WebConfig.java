package com.example.student_api.config;

import com.example.student_api.enums.UserRole;
import com.example.student_api.service.CustomUserDetailsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Autowired
    private CustomUserDetailsService userDetailsService;

    @Autowired
    private JWTAuthenticationFilter jwtAuthenticationFilter;

    @Value("${upload.dir}")
    private String uploadDir;

    @Value("${client.url}")
    private String clientUrl;

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry)
    {
        registry.addResourceHandler("/api/v1/student/uploads/**")
                .addResourceLocations("file:" + uploadDir + "/");
    }

    @Override
    public void addCorsMappings(CorsRegistry registry)
    {
        registry.addMapping("/api/v1/**")
                .allowedOrigins(clientUrl)
                .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")
                .allowedHeaders("*")
                .allowCredentials(true);
    }


    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws Exception {

        httpSecurity
                .csrf(csrf -> csrf.disable() ) /*Disable csrf for post requests*/
                .cors( cors -> {})
                .authorizeHttpRequests(
                        request -> request
                                .requestMatchers( "/api/v1/login").permitAll()

/*------------------------------------Permissions on student endpoint-----------------------------------*/
                                .requestMatchers("/api/v1/student/get").hasAnyRole(
                                        UserRole.ADMIN.name(),
                                        UserRole.STUDENT.name()
                                )
                                .requestMatchers("/api/v1/student/get-for-class/**").hasAnyRole(
                                        UserRole.ADMIN.name(),
                                        UserRole.STUDENT.name()
                                )
                                .requestMatchers("/api/v1/student/create").hasRole(
                                        UserRole.ADMIN.name()
                                )
                                .requestMatchers("/api/v1/student/update").hasAnyRole(
                                        UserRole.ADMIN.name(),
                                        UserRole.STUDENT.name()
                                )
                                .requestMatchers( "/api/v1/student/delete/**").hasAnyRole(
                                        UserRole.ADMIN.name()
                                )

                                .anyRequest().authenticated()
                )
                //.formLogin(Customizer.withDefaults())
                .httpBasic( Customizer.withDefaults() )
                .addFilterBefore( jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class );

        return httpSecurity.build();
    }

    // @Bean
    public UserDetailsService userDetailsService()
    {
        UserDetails dan = User.withUsername("dan")
                .password("{noop}dan")
                .roles("USER")
                .build();

        UserDetails joe = User.withUsername("joe")
                .password("{noop}joe")
                .roles("USER")
                .build();


        return new InMemoryUserDetailsManager(dan, joe);
    }

    @Bean
    public BCryptPasswordEncoder bCryptPasswordEncoder()
    {
        return new BCryptPasswordEncoder(14);
    }

    @Bean
    public AuthenticationProvider authenticationProvider()
    {
        DaoAuthenticationProvider provider = new DaoAuthenticationProvider();

        provider.setUserDetailsService( userDetailsService );
        provider.setPasswordEncoder(NoOpPasswordEncoder.getInstance());
        //provider.setPasswordEncoder( bCryptPasswordEncoder() );

        return provider;
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration authenticationConfiguration) throws Exception {
        return authenticationConfiguration.getAuthenticationManager();
    }
}
