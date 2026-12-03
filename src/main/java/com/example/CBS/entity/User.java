package com.example.CBS.entity;
import com.example.CBS.enums.Role;
import jakarta.persistence.*;
import lombok.Data;

    @Entity
    @Table(name = "users")
    @Data
    public class User {
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        private String name;

        @Column(unique = true, nullable = false)
        private String email;

        private String password;

        @Enumerated(EnumType.STRING)
        private Role role;

        private String profileImagePath; // customer's uploaded photo
    }

