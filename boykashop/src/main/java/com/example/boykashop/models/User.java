package com.example.boykashop.models;

import java.util.*;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

@Entity 
@Table(name = "users") 
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder

public class User extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) 
    private Long id;

    @Column(name = "fullname", length = 100) 
    private String fullName;

    @Column(name = "phone_number", unique = true, nullable = false, length = 10) // số điện thoại phải duy nhất và không được để trống
    private String phoneNumber;

    @Column(length = 200)
    private String address;

    @Column(nullable = false, unique = true, length = 100) // email phải duy nhất và không được để trống
    private String password;

    @Column(name = "is_active")
    private boolean isActive;

    @Column(name = "date_of_birth")
    private Date dateOfBirth;

    @Column(name = "facebook_account_id")
    private Long facebookAccountId;

    @Column(name = "google_account_id")
    private Long googleAccountId;

    @ManyToOne
    @JoinColumn(name = "role_id") 
    private Role roleId; 

}
