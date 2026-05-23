
/*

package com.ait.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.ait.service.CustomUserDetailsService;

@Configuration
public class SecurityConfig {

    @Autowired
    private CustomUserDetailsService userDetailsService;

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

        http
            .csrf(csrf -> csrf.disable())
            .cors(cors -> {})

            // DB USERS
            .userDetailsService(userDetailsService)

            .authorizeHttpRequests(auth -> auth

                // ✅ PUBLIC
                .requestMatchers("/auth/**").permitAll()

                // ✅ ALLOW IMAGES
                .requestMatchers("/images/**").permitAll()

                // ✅ PRODUCTS
                .requestMatchers("/products").permitAll()

                // admin only
                .requestMatchers("/products/**").hasRole("ADMIN")

                // ✅ CART
                .requestMatchers("/cart/**")
                .hasAnyRole("USER", "ADMIN")

                // ✅ USER APIs
                .requestMatchers("/user/all")
                .hasRole("ADMIN")

                .requestMatchers("/user/**")
                .hasAnyRole("USER", "ADMIN")

                // everything else
                .anyRequest().authenticated()
            )

            .httpBasic(httpBasic -> {});

        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return NoOpPasswordEncoder.getInstance();
    }
}  */




/*
package com.ait.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.ait.service.CustomUserDetailsService;

@Configuration
public class SecurityConfig {

    @Autowired
    private CustomUserDetailsService userDetailsService;

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

        http
            .csrf(csrf -> csrf.disable())
            .cors(cors -> {})

            // DB USERS
            .userDetailsService(userDetailsService)

            .authorizeHttpRequests(auth -> auth

                // ✅ PUBLIC
                .requestMatchers("/auth/**").permitAll()

                // ✅ ALLOW IMAGES
                .requestMatchers("/images/**").permitAll()

                // ✅ PRODUCTS
                .requestMatchers("/products").permitAll()

                // ADMIN ONLY
                .requestMatchers("/products/**").hasRole("ADMIN")

                // ✅ CART
                .requestMatchers("/cart/**")
                .hasAnyRole("USER", "ADMIN")

                // ✅ USER APIs
                .requestMatchers("/user/all")
                .hasRole("ADMIN")

                .requestMatchers("/user/**")
                .hasAnyRole("USER", "ADMIN")

                // EVERYTHING ELSE
                .anyRequest().authenticated()
            )

            .httpBasic(httpBasic -> {});

        return http.build();
    }

    // ✅ PASSWORD ENCRYPTION
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
} */





/*


package com.ait.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import org.springframework.http.HttpMethod;

import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.ait.service.CustomUserDetailsService;

@Configuration
public class SecurityConfig {

    @Autowired
    private CustomUserDetailsService userDetailsService;

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

        http
            .csrf(csrf -> csrf.disable())

            .cors(cors -> {})

            .userDetailsService(userDetailsService)

            .authorizeHttpRequests(auth -> auth

                // PUBLIC
                .requestMatchers("/auth/**").permitAll()

                .requestMatchers("/images/**").permitAll()

                // PRODUCTS PUBLIC
                .requestMatchers(HttpMethod.GET, "/products/**")
                .permitAll()

                // ADMIN ONLY
                .requestMatchers(HttpMethod.POST, "/products/**")
                .hasRole("ADMIN")

                .requestMatchers(HttpMethod.PUT, "/products/**")
                .hasRole("ADMIN")

                .requestMatchers(HttpMethod.DELETE, "/products/**")
                .hasRole("ADMIN")

                // CART
                .requestMatchers("/cart/**")
                .hasAnyRole("USER", "ADMIN")

                // USERS
                .requestMatchers("/user/**")
                .hasAnyRole("USER", "ADMIN")

                .anyRequest().authenticated()
            );

        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}  */






package com.ait.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import org.springframework.http.HttpMethod;

import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.ait.service.CustomUserDetailsService;

@Configuration
public class SecurityConfig {

    @Autowired
    private CustomUserDetailsService userDetailsService;

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

        http
            .csrf(csrf -> csrf.disable())

            .cors(cors -> {})

            .userDetailsService(userDetailsService)

            .authorizeHttpRequests(auth -> auth

                // =====================
                // PUBLIC
                // =====================

                .requestMatchers("/auth/**").permitAll()

                .requestMatchers("/images/**").permitAll()

                // =====================
                // USER APIs TEMP PUBLIC
                // =====================

                .requestMatchers("/user/upload/**").permitAll()

                .requestMatchers("/user/update/**").permitAll()

                .requestMatchers(HttpMethod.GET, "/user/**").permitAll()

                // =====================
                // PRODUCTS
                // =====================

                .requestMatchers(HttpMethod.GET, "/products/**")
                .permitAll()

                .requestMatchers(HttpMethod.POST, "/products/**")
                .permitAll()

                .requestMatchers(HttpMethod.PUT, "/products/**")
                .permitAll()

                .requestMatchers(HttpMethod.DELETE, "/products/**")
                .permitAll()

                // =====================
                // CART
                // =====================

                .requestMatchers("/cart/**")
                .permitAll()

                // =====================
                // EVERYTHING
                // =====================

                .anyRequest().permitAll()
            );

        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}