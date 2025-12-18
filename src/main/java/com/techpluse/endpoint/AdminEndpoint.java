package com.techpluse.endpoint;

import com.techpluse.dtos.UserDto;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.UUID;

public interface AdminEndpoint {

    public ResponseEntity<UserDto> createAdmin(@RequestBody UserDto userDto);

    public ResponseEntity<String> assignAdminRole(@PathVariable("userId") UUID userId);
}
