package com.techpluse.service;

import com.techpluse.dtos.UserDto;

import java.util.UUID;

public interface AdminService {

    public UserDto createAdmin(UserDto userDto) ;

    public void assignAdminRole(UUID userId);


}
