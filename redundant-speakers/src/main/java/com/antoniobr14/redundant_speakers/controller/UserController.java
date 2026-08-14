package com.antoniobr14.redundant_speakers.controller;

import com.antoniobr14.redundant_speakers.dto.UserResponsDTO;
import com.antoniobr14.redundant_speakers.entity.User;
import com.antoniobr14.redundant_speakers.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping

    public UserResponsDTO saveUser(@RequestBody User user){

        return userService.saveUser(user);
    }



}
