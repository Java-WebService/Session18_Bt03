package com.re.dto;

import lombok.Data;

@Data
public class RegisterRequest {
    private String email;
    private String password;
    private String role; // ROLE_CUSTOMER, vb
}
