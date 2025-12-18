package com.techpluse.util;

import com.techpluse.dtos.UserDto;
import com.techpluse.entities.Role;
import com.techpluse.exceptions.ExistDataException;
import com.techpluse.exceptions.InvalidInputException;
import com.techpluse.repositries.RoleRepository;
import com.techpluse.repositries.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.util.StringUtils;

import java.util.Set;
import java.util.stream.Collectors;

@RequiredArgsConstructor
public class Validation {

    private final UserRepository userRepository;

    private final RoleRepository roleRepository;

    public void userValidation(UserDto userDto)
            throws InvalidInputException, ExistDataException {

        if (!StringUtils.hasText(userDto.getName())) {
            throw new InvalidInputException("Name is invalid");
        }

        if (!StringUtils.hasText(userDto.getEmail())
                || !userDto.getEmail().matches(AppConstants.EMAIL_REGEX)) {
            throw new InvalidInputException("Email is invalid");
        }

        boolean existsEmail = userRepository.existsByEmail(userDto.getEmail());
        if (existsEmail) {
            throw new ExistDataException("Email already exists");
        }

        if (!StringUtils.hasText(userDto.getPassword())) {
            throw new InvalidInputException("Password is invalid");
        }

        Set<String> validRoleNames = roleRepository.findAll()
                .stream()
                .map(Role::getName)
                .collect(Collectors.toSet());

    }

}
