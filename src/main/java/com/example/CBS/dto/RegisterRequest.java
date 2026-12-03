package com.example.CBS.dto;
import com.example.CBS.enums.Role;
import lombok.Data;

@Data
public class RegisterRequest {
    private String name;
    private String email;
    private String password;
    private Role role; // ADMIN or CUSTOMER
}
