/*package com.ait.service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ait.model.User;
import com.ait.repository.UserRepository;

@Service
public class AuthService {

    @Autowired
    private UserRepository repo;

    public String signup(User user){
        repo.save(user);
        return "Registered";
    }

    public User login(String email, String password){
        User user = repo.findByEmail(email);

        if(user != null && user.getPassword().equals(password)){
            return user;
        }
        return null;
    } 
 
}   */ 




package com.ait.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.ait.model.User;
import com.ait.repository.UserRepository;

@Service
public class AuthService {

    @Autowired
    private UserRepository repo;

    @Autowired
    private PasswordEncoder passwordEncoder;

    // ✅ SIGNUP
    public String signup(User u){

        // encrypt password
        u.setPassword(
            passwordEncoder.encode(u.getPassword())
        );

        repo.save(u);

        return "User Registered Successfully";
    }

    // ✅ LOGIN
    public User login(String email, String password){

        User user = repo.findByEmail(email);

        if(user == null){
            throw new RuntimeException("User Not Found");
        }

        // compare encrypted password
        if(!passwordEncoder.matches(password, user.getPassword())){
            throw new RuntimeException("Invalid Password");
        }

        return user;
    }
} 
