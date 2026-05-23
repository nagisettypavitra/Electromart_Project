

package com.ait.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ait.model.User;
import com.ait.repository.UserRepository;

import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserRepository repo;

    // ✅ GET USER
    public User getUser(Integer id){
        return repo.findById(id).get();
    }

   
    
    public String updateUser(Integer id, User u){

        User existing = repo.findById(id).get();

        existing.setName(u.getName());
        existing.setEmail(u.getEmail());
        existing.setRole(u.getRole());

        if(u.getPassword() != null && !u.getPassword().isEmpty()){
            existing.setPassword(u.getPassword());
        }

        repo.save(existing);

        return "User Updated";
    }

    // ✅ LOGIN (returns FULL USER including image)
    public User login(User u) {

        User user = repo.findByEmail(u.getEmail());

        if(user == null){
            throw new RuntimeException("User not found");
        }

        if(!user.getPassword().equals(u.getPassword())){
            throw new RuntimeException("Invalid password");
        }

        return user;   // 🔥 includes profileImage also
    }

    // ✅ UPDATE PROFILE IMAGE
    public void updateProfileImage(Integer id, String image){

        User user = repo.findById(id).get();
        user.setProfileImage(image);

        repo.save(user);
    }

    // ✅ DELETE USER
    public void deleteUser(Integer id){
        repo.deleteById(id);
    }

    // ✅ DELETE ALL USERS
    public void deleteAll(){
        repo.deleteAll();
    }

    // ✅ GET ALL USERS
    public List<User> getAll(){
        return repo.findAll();
    }
} 

/*
package com.ait.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.ait.model.User;
import com.ait.repository.UserRepository;

import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserRepository repo;

    // ✅ PASSWORD ENCODER
    @Autowired
    private PasswordEncoder passwordEncoder;

    // ✅ GET USER
    public User getUser(Integer id){
        return repo.findById(id).get();
    }

    // ✅ UPDATE USER
    public String updateUser(Integer id, User u){

        User existing = repo.findById(id).get();

        existing.setName(u.getName());
        existing.setEmail(u.getEmail());
        existing.setRole(u.getRole());

        // ✅ ENCRYPT PASSWORD
        if(u.getPassword() != null && !u.getPassword().isEmpty()){

            existing.setPassword(
                passwordEncoder.encode(u.getPassword())
            );
        }

        repo.save(existing);

        return "User Updated";
    }

    // ✅ LOGIN
    public User login(User u) {

        User user = repo.findByEmail(u.getEmail());

        if(user == null){
            throw new RuntimeException("User not found");
        }

        // ✅ CHECK ENCRYPTED PASSWORD
        if(!passwordEncoder.matches(
                u.getPassword(),
                user.getPassword()
        )){
            throw new RuntimeException("Invalid password");
        }

        return user;
    }

    // ✅ REGISTER USER
    public User register(User user){

        // ✅ ENCRYPT PASSWORD
        user.setPassword(
            passwordEncoder.encode(user.getPassword())
        );

        return repo.save(user);
    }

    // ✅ UPDATE PROFILE IMAGE
    public void updateProfileImage(Integer id, String image){

        User user = repo.findById(id).get();

        user.setProfileImage(image);

        repo.save(user);
    }

    // ✅ DELETE USER
    public void deleteUser(Integer id){
        repo.deleteById(id);
    }

    // ✅ DELETE ALL USERS
    public void deleteAll(){
        repo.deleteAll();
    }

    // ✅ GET ALL USERS
    public List<User> getAll(){
        return repo.findAll();
    }
}  */