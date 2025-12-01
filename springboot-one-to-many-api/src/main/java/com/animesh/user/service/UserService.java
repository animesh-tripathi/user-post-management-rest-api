package com.animesh.user.service;

import com.animesh.user.dto.UserDto;

import java.util.List;

public interface UserService {
    UserDto addUser(UserDto userDto);
    UserDto getUser(Long id);
    List<UserDto> getAllUsers();
    UserDto updateUser(UserDto userDto,Long id);
    void deleteUser(Long id);
}
