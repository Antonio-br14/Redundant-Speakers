package com.antoniobr14.redundant_speakers.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "user_profiles")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class UserProfile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private String displayName;
    @Column(length = 500)
    private String bio;
    private String profilePictureUrl;
    //private Song sonOfTheMoment
    @OneToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

}
