package com.example.boykashop.services;

import com.example.boykashop.dtos.UserDTO;
import com.example.boykashop.models.User;

public interface IUserService {
    User createUser(UserDTO userDTO);
    String login(String phoneNumber, String password);
}
