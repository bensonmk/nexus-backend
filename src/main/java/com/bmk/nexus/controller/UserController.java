package com.bmk.nexus.controller;

import com.bmk.nexus.dto.request.UserRequestDto;
import com.bmk.nexus.dto.response.UserResponseDto;
import com.bmk.nexus.entity.User;
import com.bmk.nexus.mapper.UserMapper;
import com.bmk.nexus.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;
    private final UserMapper userMapper;

    public UserController(UserService userService, UserMapper userMapper) {
        this.userService = userService;
        this.userMapper = userMapper;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public UserResponseDto createUser(@Valid @RequestBody UserRequestDto requestDto) {

        User user = userService.createUser(requestDto);

        return userMapper.toResponseDto(user);
    }
}
