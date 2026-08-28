package com.antoniobr14.redundant_speakers.controller;

import com.antoniobr14.redundant_speakers.dto.UserRequestDTO;
import com.antoniobr14.redundant_speakers.dto.UserResponsDTO;
import com.antoniobr14.redundant_speakers.entity.User;
import com.antoniobr14.redundant_speakers.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping

    public UserResponsDTO saveUser(@RequestBody UserRequestDTO requestDTO){

        User user = new User();

        user.setUsername(requestDTO.getUsername());
        user.setEmail(requestDTO.getEmail());
        user.setPassword(requestDTO.getPassword());

        return userService.saveUser(user);
    }

    @GetMapping
    public List<UserResponsDTO> getUSer(){
        return userService.findAllUsers();
    }


}
