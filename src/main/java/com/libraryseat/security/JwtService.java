package com.libraryseat.security;

public interface JwtService {

    String extractEmail(String token);

    boolean validateToken(String token);

	String generateToken(String email, String role);

	String extractRole(String token);
}
