package com.antoniobr14.redundant_speakers.dto;

import com.antoniobr14.redundant_speakers.entity.User;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.Optional;


@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class UserResponsDTO {

    private Long id;
    private String username;
    private String email;
    private LocalDateTime createdAt;

}
