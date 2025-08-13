package com.example.boykashop.repositories;

import java.util.*;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.boykashop.models.*;

public interface UserRepository extends JpaRepository<User, Long> {
    boolean existsByPhoneNumber(String phoneNumber);
    Optional<User> findByPhoneNumber(String phoneNumber);  //optional là 0 hoặc 1 để tránh nullpointer exception; list là 0 hoặc nhiều
    
}
