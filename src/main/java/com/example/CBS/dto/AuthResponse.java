package com.example.CBS.dto;
import lombok.AllArgsConstructor;
import lombok.Data;
import com.example.CBS.dto.AuthResponse;

@Data
@AllArgsConstructor
public class AuthResponse {
    private String token;
    private String role;
}
