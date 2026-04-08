package com.klef.fsad.exam.controller;

import com.klef.fsad.exam.entity.User;
import com.klef.fsad.exam.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "*")
public class UserController {

    @Autowired
    private UserRepository userRepository;

    @PostMapping("/register")
    public User register(@RequestBody User user) {
        return userRepository.save(user);
    }

    @PostMapping("/login")
    public User login(@RequestBody User user) {
        User foundUser = userRepository.findByEmail(user.getEmail());
        // Check if user exists and password matches
        if (foundUser != null && foundUser.getPassword().equals(user.getPassword())) {
            return foundUser;
        }
        return new User(); // Return an empty user object if login fails
    }
}