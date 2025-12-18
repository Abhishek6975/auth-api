package com.techpluse.endpoint;

import com.techpluse.dtos.LoginRequest;
import com.techpluse.dtos.LoginResponse;
import com.techpluse.dtos.UserDto;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;

public interface AuthEndpoint {

    ResponseEntity<LoginResponse> login(@RequestBody LoginRequest loginRequest);

    ResponseEntity<UserDto> registerUser(@RequestBody UserDto userDto);

}
