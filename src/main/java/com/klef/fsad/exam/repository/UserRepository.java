package com.klef.fsad.exam.repository;

import com.klef.fsad.exam.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    // This line is CRITICAL for login to work
    User findByEmail(String email);
}