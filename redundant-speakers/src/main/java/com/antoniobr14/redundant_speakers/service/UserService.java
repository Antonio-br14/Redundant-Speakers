package com.antoniobr14.redundant_speakers.service;

import com.antoniobr14.redundant_speakers.dto.UserResponsDTO;
import com.antoniobr14.redundant_speakers.entity.User;
import com.antoniobr14.redundant_speakers.repository.UserRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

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
        User userSaved = userRepository.save(user);

        return new UserResponsDTO(userSaved.getId(),userSaved.getUsername(),userSaved.getEmail(),userSaved.getCreatedAt());


    }




}
