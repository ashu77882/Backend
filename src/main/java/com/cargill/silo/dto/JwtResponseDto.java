package com.cargill.silo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO for sending a JWT token back to the client after a successful login.
 */
@Data
@NoArgsConstructor // Creates the default no-argument constructor
@AllArgsConstructor // THE FIX: Creates a constructor that accepts all fields (in this case, the token string)
public class JwtResponseDto {
    private String token;
}
