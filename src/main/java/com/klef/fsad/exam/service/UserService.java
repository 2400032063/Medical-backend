package com.klef.fsad.exam.service;

import com.klef.fsad.exam.entity.User;
import java.util.List;

public interface UserService {
    User registerUser(User user);
    User loginUser(String email, String password);
    List<User> getAllDoctors();
}