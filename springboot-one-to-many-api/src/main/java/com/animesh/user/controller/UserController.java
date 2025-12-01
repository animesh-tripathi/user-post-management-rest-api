package com.animesh.user.controller;

import com.animesh.post.dto.PostDto;
import com.animesh.user.dto.UserDto;
import com.animesh.user.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {
    private UserService userService;

    @Autowired
    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    ResponseEntity<UserDto> addUser(@RequestBody UserDto userDto){
        return new ResponseEntity(userService.addUser(userDto), HttpStatus.CREATED);
    }

    @GetMapping("{id}")
    ResponseEntity<UserDto> getUser(@PathVariable("id") Long userId){
        return ResponseEntity.ok(userService.getUser(userId));
    }

    @GetMapping
    ResponseEntity<List<UserDto>> getAllUsers(){
        return ResponseEntity.ok(userService.getAllUsers());
    }

    @PutMapping("{id}")
    ResponseEntity<UserDto> updateUser(@RequestBody UserDto userDto,@PathVariable("id") Long userId){
        return ResponseEntity.ok(userService.updateUser(userDto,userId));
    }

    @DeleteMapping("{id}")
    ResponseEntity<String> deleteUser(@PathVariable("id") Long userId){
        userService.deleteUser(userId);
        return ResponseEntity.ok("User deleted successfully with id "+userId);
    }
}
