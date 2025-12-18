package com.techpluse.service.impl;

import com.techpluse.dtos.UserDto;
import com.techpluse.entities.Role;
import com.techpluse.entities.User;
import com.techpluse.exceptions.ResourceNotFoundException;
import com.techpluse.repositries.RoleRepository;
import com.techpluse.repositries.UserRepository;
import com.techpluse.service.UserService;
import com.techpluse.util.AppConstants;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
import java.util.Set;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    private final ModelMapper modelMapper;

    private final RoleRepository roleRepository;

    @Override
    public UserDto createUser(UserDto userDto) {

        if (userDto == null || userDto.getEmail() == null || userDto.getEmail().isBlank()) {
            throw new IllegalArgumentException("Email is required");
        }

        if(userRepository.existsByEmail(userDto.getEmail())){
            throw new IllegalArgumentException("Email already exists");
        }
        User user = modelMapper.map(userDto, User.class);

        Role userRole = roleRepository.findByName(AppConstants.USER)
                .orElseGet(() -> roleRepository.save(new Role(null, AppConstants.USER)));

        user.setRoles(Set.of(userRole));
        user.setEnable(true);
        User saveUser = userRepository.save(user);
        return modelMapper.map(saveUser, UserDto.class);
    }

    @Override
    public UserDto getUserByEmail(String email) {
        User user = userRepository.findByEmail(email).orElseThrow(() -> new ResourceNotFoundException("User Not Found"));
        return modelMapper.map(user,UserDto.class);
    }

    @Override
    public UserDto updateUser(UserDto userDto, String userId) {

        UUID uid = UUID.fromString(userId);
        User user = userRepository.findById(uid).orElseThrow(() -> new ResourceNotFoundException("User Not Found"));

        if(userDto.getName() != null) user.setName(userDto.getName());
        if(userDto.getPassword() != null) user.setPassword(userDto.getPassword());
        user.setUpdatedAt(Instant.now());
        User updateUser = userRepository.save(user);

        return modelMapper.map(updateUser , UserDto.class);
    }

    @Override
    public void deleteUser(String userId) {
        UUID uid = UUID.fromString(userId);
        User user = userRepository.findById(uid).orElseThrow(() -> new ResourceNotFoundException("User Not Found"));
        userRepository.delete(user);
    }

    @Override
    public UserDto getUserById(String userId) {
        UUID uid = UUID.fromString(userId);
        User user = userRepository.findById(uid).orElseThrow(() -> new ResourceNotFoundException("User Not Found"));
        return modelMapper.map(user,UserDto.class);
    }

    @Override
    public List<UserDto> getAllUsers() {
       return userRepository.findAll().stream().map(user -> modelMapper.map(user,UserDto.class)).toList();
    }
}
