package com.techpluse.controller;

import com.techpluse.dtos.UserDto;
import com.techpluse.endpoint.UserEndpoint;
import com.techpluse.service.UserService;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@Tag(name = "User",description = "Authetication User Operation API's")
@RequestMapping("/api/v1/user")
@RequiredArgsConstructor
public class UserController implements UserEndpoint {

    private final UserService userService;

    @PostMapping()
    public ResponseEntity<UserDto> createUser(@RequestBody UserDto userDto) {

        return ResponseEntity.status(HttpStatus.CREATED).body(userService.createUser(userDto));
    }

    @GetMapping("/email/{email}")
    public ResponseEntity<UserDto> getUserByEmail(@PathVariable("email") String email) {

        return ResponseEntity.status(HttpStatus.OK).body(userService.getUserByEmail(email));
    }

    @DeleteMapping("/{userid}")
    public void deleteUser(@PathVariable("userid") String userid) {

        userService.deleteUser(userid);
    }

    @PutMapping("/{userid}")
    public ResponseEntity<UserDto> updateUser(@RequestBody UserDto userDto, @PathVariable("userid") String userid){
        return ResponseEntity.status(HttpStatus.NO_CONTENT).body(userService.updateUser(userDto,userid));
    }

    @GetMapping("/{userid}")
    public ResponseEntity<UserDto> getUserById(@PathVariable("userid") String userid) {
        return ResponseEntity.status(HttpStatus.OK).body(userService.getUserById(userid));
    }

}
