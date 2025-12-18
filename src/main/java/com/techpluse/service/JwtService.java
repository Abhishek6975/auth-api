package com.techpluse.service;

import com.techpluse.entities.User;
import org.springframework.security.core.userdetails.UserDetails;

public interface JwtService {

    String generateAccessToken(User user);

    boolean isAccessToken(String token);

    String extractUserName(String token);

    Boolean validateToken(String token, UserDetails userDetails);
}
