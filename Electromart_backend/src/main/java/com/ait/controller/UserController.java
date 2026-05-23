





package com.ait.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.ait.model.User;
import com.ait.service.UserService;

import java.io.File;
import java.util.List;

@RestController
@RequestMapping("/user")
@CrossOrigin(origins = "*")
public class UserController {

    @Autowired
    private UserService service;

    // ✅ GET USER
    @GetMapping("/{id}")
    public User get(@PathVariable Integer id) {
        return service.getUser(id);
    }

    // ✅ UPDATE USER
    @PutMapping("/update/{id}")
    public String updateUser(@PathVariable Integer id, @RequestBody User u) {
        return service.updateUser(id, u);
    }

    // ✅ UPLOAD IMAGE (FIXED)
    @PostMapping("/upload/{id}")
    public String upload(
            @PathVariable Integer id,
            @RequestParam("file") MultipartFile file) {

        try {
            // Dynamic project path
            String dir = System.getProperty("user.dir")
                    + "/src/main/resources/static/images/";

            File folder = new File(dir);

            // create folder if not exists
            if (!folder.exists()) {
                folder.mkdirs();
            }

            String fileName = file.getOriginalFilename();

            // save image
            file.transferTo(new File(dir + fileName));

            // update db
            service.updateProfileImage(id, fileName);

            return "Image Uploaded Successfully";

        } catch (Exception e) {
            e.printStackTrace();
            return "Upload Failed";
        }
    }

    // ✅ GET ALL USERS
    @GetMapping("/all")
    public List<User> getAll() {
        return service.getAll();
    }

    // ✅ DELETE USER
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id) {
        service.deleteUser(id);
    }

    // ✅ DELETE ALL USERS
    @DeleteMapping("/all")
    public void deleteAll() {
        service.deleteAll();
    }
}  
