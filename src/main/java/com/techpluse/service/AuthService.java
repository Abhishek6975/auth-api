package com.techpluse.service;

import com.techpluse.dtos.LoginRequest;
import com.techpluse.dtos.LoginResponse;
import com.techpluse.dtos.UserDto;

public interface AuthService {

    public LoginResponse login(LoginRequest loginRequest) ;

    UserDto registerUser(UserDto userDto);
}
