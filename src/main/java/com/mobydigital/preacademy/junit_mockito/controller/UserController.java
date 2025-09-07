package com.mobydigital.preacademy.junit_mockito.controller;

import com.mobydigital.preacademy.junit_mockito.dto.PostDto;
import com.mobydigital.preacademy.junit_mockito.dto.UserDto;
import com.mobydigital.preacademy.junit_mockito.service.UserService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public List<UserDto> getAllUsers() {
        return userService.getAllUsers();
    }

    @GetMapping("/{id}")
    public UserDto getUserById(@PathVariable Long id) {
        return userService.getUserById(id);
    }

    @GetMapping("/{id}/posts")
    public List<PostDto> getPostsByUser(@PathVariable Long id) {
        return userService.getPostsByUser(id);
    }
}
