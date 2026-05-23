package com.ait.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import com.ait.model.User;
import com.ait.service.AuthService;

@RestController
@RequestMapping("/auth")
@CrossOrigin(origins = "http://localhost:5174")  //this connects backend to frontend
public class AuthController {

    @Autowired
    private AuthService service;
    @Autowired
    private PasswordEncoder passwordEncoder;

    @PostMapping("/signup")
    public String signup(@RequestBody User u){
        return service.signup(u);
    }

   @PostMapping("/login")
    public User login(@RequestBody User u){
        return service.login(u.getEmail(), u.getPassword());
    }

}   


