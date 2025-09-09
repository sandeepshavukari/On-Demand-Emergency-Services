package com.sandeep.controller;

// UserController.java
import com.sandeep.entity.User;
import com.sandeep.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserRepository userRepository;

@PostMapping("/add")
public ResponseEntity<User> addUser(@RequestBody User user) {
    System.out.println("/api/users/add hit!");
    System.out.println("Incoming JSON -> " + user.getName() + ", " + user.getEmail());

    User saved = userRepository.save(user);
    System.out.println(" Saved in DB with ID: " + saved.getUserId());
    return ResponseEntity.ok(saved);
}



    @GetMapping("/all")
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }
}
