package com.klef.fsad.exam.service;

import com.klef.fsad.exam.entity.User;
import com.klef.fsad.exam.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List; // ADD THIS IMPORT TO FIX THE RED ERROR

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Override
    public User registerUser(User user) {
        return userRepository.save(user);
    }

    @Override
    public User loginUser(String email, String password) {
        User user = userRepository.findByEmail(email);
        if (user != null && user.getPassword().equals(password)) {
            return user;
        }
        return null;
    }

    @Override
    public List<User> getAllDoctors() {
        // This will return all users who have the role 'DOCTOR'
        return userRepository.findAll().stream()
               .filter(u -> "DOCTOR".equals(u.getRole()))
               .toList();
    }
}