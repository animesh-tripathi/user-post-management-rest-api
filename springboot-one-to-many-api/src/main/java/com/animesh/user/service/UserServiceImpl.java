package com.animesh.user.service;

import com.animesh.user.dto.UserDto;
import com.animesh.user.entity.User;
import com.animesh.user.exceptions.ResourceNotFoundException;
import com.animesh.user.repository.UserRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.config.Task;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class UserServiceImpl implements UserService{
    private UserRepository userRepository;
    private ModelMapper modelMapper;

    @Autowired
    public UserServiceImpl(UserRepository userRepository,ModelMapper modelMapper) {
        this.userRepository = userRepository;
        this.modelMapper=modelMapper;
    }

    @Override
    public UserDto addUser(UserDto userDto) {
        User savedUser = userRepository.save(modelMapper.map(userDto,User.class));
        return modelMapper.map(savedUser,UserDto.class);
    }

    @Override
    public UserDto getUser(Long id) {
        User user = userRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("User not found with id "+id));
        return modelMapper.map(user, UserDto.class);
    }

    @Override
    public List<UserDto> getAllUsers() {
        List<User> users = userRepository.findAll();
        List<UserDto> userDtos = users.stream().map((User user) -> modelMapper.map(user,UserDto.class)).collect(Collectors.toUnmodifiableList());
        return userDtos;
    }

    @Override
    public UserDto updateUser(UserDto userDto, Long id) {
        User user = userRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("User does not exists with id "+id));
        user.setEmail(userDto.getEmail());
        user.setFirstName(userDto.getFirstName());
        user.setLastName(userDto.getLastName());
        return modelMapper.map(userRepository.save(user),UserDto.class);
    }

    @Override
    public void deleteUser(Long id) {
        User user = userRepository.findById(id).orElseThrow(()-> new ResourceNotFoundException("User does not exists with id "+id));
        userRepository.delete(user);
    }
}
