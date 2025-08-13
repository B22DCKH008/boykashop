package com.example.boykashop.services;

import org.springframework.stereotype.Service;

import com.example.boykashop.dtos.UserDTO;
import com.example.boykashop.models.Role;
import com.example.boykashop.models.User;
import com.example.boykashop.repositories.RoleRepository;
import com.example.boykashop.repositories.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserService implements IUserService {
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    @Override
    public User createUser(UserDTO userDTO) {
        if(userRepository.existsByPhoneNumber(userDTO.getPhoneNumber())) {
            throw new RuntimeException("User with this phone number already exists");
        }
        User newUser = User.builder()
                .fullName(userDTO.getFullName())
                .phoneNumber(userDTO.getPhoneNumber())
                .password(userDTO.getPassword())
                .address(userDTO.getAddress())
                .dateOfBirth(userDTO.getDateOfBirth())
                .facebookAccountId(userDTO.getFacebookAccountId())
                .googleAccountId(userDTO.getGoogleAccountId())
                .build();
        Role role = roleRepository.findById(userDTO.getRoleId())
                .orElseThrow(() -> new RuntimeException("Role not found"));
        newUser.setRoleId(role);
        if(userDTO.getFacebookAccountId() == 0 && userDTO.getGoogleAccountId() == 0) {
            String password = userDTO.getPassword();
        }
        return userRepository.save(newUser);
    }

    @Override
    public String login(String phoneNumber, String password) {
        if(userRepository.existsByPhoneNumber(phoneNumber)) {
            User user = userRepository.findByPhoneNumber(phoneNumber)
                                      .orElseThrow(() -> new RuntimeException("User not found"));
            if(user.getPassword().equals(password)) {
                return "Login successful"; 
            } else {
                throw new RuntimeException("Invalid password");
            }
        } else {
            throw new RuntimeException("User does not exist");
        }
    }

}
