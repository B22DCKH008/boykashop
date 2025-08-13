package com.example.boykashop.dtos;

import java.util.*;

import com.example.boykashop.models.Role;
import com.example.boykashop.models.User;
import com.example.boykashop.repositories.RoleRepository;
import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.validation.constraints.*;
import lombok.*;

@Data
@AllArgsConstructor

public class UserDTO {

    @JsonProperty("fullname")
    private String fullName;

    @JsonProperty("phone_number")
    @NotBlank(message = "Số điện thoại không được để trống")
    private String phoneNumber;

    private String address;

    @NotBlank(message = "mk không được để trống")
    private String password;

    @JsonProperty("retype_password")
    private String retypePassword;

    @JsonProperty("date_of_birth")
    private Date dateOfBirth;

    @JsonProperty("facebook_account_id")
    private Long facebookAccountId;

    @JsonProperty("google_account_id")
    private Long googleAccountId;

    @JsonProperty("role_id")
    @NotNull(message = "Role ID không được để trống")
    private long roleId;

}
