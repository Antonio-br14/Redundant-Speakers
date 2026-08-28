package com.antoniobr14.redundant_speakers.service;

import com.antoniobr14.redundant_speakers.dto.UserResponsDTO;
import com.antoniobr14.redundant_speakers.entity.User;
import com.antoniobr14.redundant_speakers.repository.UserRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public UserResponsDTO saveUser(User user){

        Optional<User> userExisting = userRepository.findByUsername(user.getUsername());

        if (userExisting.isPresent()){
            throw new IllegalArgumentException("Username already exists");
        }

        user.setCreatedAt(LocalDateTime.now());
        user.setEnabled(true);
        User userSaved = userRepository.save(user);

        return new UserResponsDTO(userSaved.getId(),userSaved.getUsername(),userSaved.getEmail(),userSaved.getCreatedAt());


    }

    public List<UserResponsDTO> findAllUsers(){

        List<User> users = userRepository.findAll();

        List<UserResponsDTO> response = new ArrayList<>();
        for(User user: users){
            response.add(new UserResponsDTO(user.getId(),user.getUsername(),user.getEmail(),user.getCreatedAt()));
        };

        return response;
    }




}
