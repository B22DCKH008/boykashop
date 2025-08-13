package com.example.boykashop.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.boykashop.dtos.*;
import com.example.boykashop.services.UserService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("api/v1/users")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;
    
    @PostMapping("/register")
    public ResponseEntity<?> createUser(@Valid @RequestBody UserDTO userDTO, BindingResult result) {
        try {
            if (result.hasErrors()) {
                return ResponseEntity.badRequest().body(result.getFieldErrors()
                        .stream()
                        .map(error -> error.getDefaultMessage())
                        .toList());
            }
            if(!userDTO.getPassword().equals(userDTO.getRetypePassword())){
                return ResponseEntity.badRequest().body("Passwords ko khớp");
            }
            userService.createUser(userDTO);
            return ResponseEntity.ok("User created successfully " );
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("An error occurred while creating the user: " + e.getMessage());
        }
    }

    @PostMapping("/login")
    public ResponseEntity<?> loginUser(@Valid @RequestBody UserLoginDTO loginDTO, BindingResult result) {
        try {
            if (result.hasErrors()) {
                return ResponseEntity.badRequest().body(result.getFieldErrors()
                        .stream()
                        .map(error -> error.getDefaultMessage())
                        .toList());
            }
            String token = userService.login(loginDTO.getPhoneNumber(), loginDTO.getPassword());
            if (token == null) {
                return ResponseEntity.status(401).body("không tìm thấy người dùng hoặc mật khẩu không đúng");
            }
            return ResponseEntity.ok("" + loginDTO);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("" + e.getMessage());
        }
    }
}
