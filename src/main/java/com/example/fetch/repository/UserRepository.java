package com.example.fetch.repository;

import com.example.fetch.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    boolean existsByEmail(String email);   // for checking duplicates
    Optional<User> findByEmail(String email); // for login
}
