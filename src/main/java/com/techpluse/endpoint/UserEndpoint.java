package com.techpluse.endpoint;

import com.techpluse.dtos.UserDto;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;


public interface UserEndpoint {

    public ResponseEntity<UserDto> createUser(@RequestBody UserDto userDto);

    public ResponseEntity<UserDto> getUserByEmail(@PathVariable("email") String email);

    public void deleteUser(@PathVariable("userid") String userid);

    public ResponseEntity<UserDto> updateUser(@RequestBody UserDto userDto, @PathVariable("userid") String userid);

    public ResponseEntity<UserDto> getUserById(@PathVariable("userid") String userid);
}
