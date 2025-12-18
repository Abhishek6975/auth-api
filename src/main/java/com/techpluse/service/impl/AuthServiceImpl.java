package com.techpluse.service.impl;

import com.techpluse.dtos.LoginRequest;
import com.techpluse.dtos.LoginResponse;
import com.techpluse.dtos.UserDto;
import com.techpluse.exceptions.AuthenticationFailedException;
import com.techpluse.security.CustomUserDetails;
import com.techpluse.service.AuthService;
import com.techpluse.service.JwtService;
import com.techpluse.service.UserService;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.DisabledException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserService userService;

    private final PasswordEncoder passwordEncoder;

    private final AuthenticationManager authenticationManager;

    private final ModelMapper modelMapper;

    private final JwtService jwtService;


    @Override
    public LoginResponse login(LoginRequest loginRequest) {

        try {
            Authentication authenticate = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(loginRequest.getEmail(), loginRequest.getPassword()));

            if (!authenticate.isAuthenticated()) {
                throw new AuthenticationFailedException("Invalid email or password");
            }

            CustomUserDetails customUserDetails = (CustomUserDetails) authenticate.getPrincipal();

            if(!customUserDetails.isEnabled()) {
                throw new DisabledException("Account is disabled. Please verify your email.");
            }

            String accessToken = jwtService.generateAccessToken(customUserDetails.getUser());

            return LoginResponse.builder()
                    .user(modelMapper.map(customUserDetails.getUser(), UserDto.class))
                    .token(accessToken)
                    .build();

        } catch (BadCredentialsException ex) {
            throw new AuthenticationFailedException("Invalid email or password");
        } catch (DisabledException ex) {
            throw new AuthenticationFailedException("Account is disabled. Please verify your email.");
        }

    }

    @Override
    public UserDto registerUser(UserDto userDto) {

        userDto.setPassword(passwordEncoder.encode(userDto.getPassword()));
        return userService.createUser(userDto);
    }
}
