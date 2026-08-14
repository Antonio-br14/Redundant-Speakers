package com.antoniobr14.redundant_speakers.serviceTest;

import com.antoniobr14.redundant_speakers.repository.UserRepository;
import com.antoniobr14.redundant_speakers.service.UserService;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;


@ExtendWith(MockitoExtension.class)
public class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private UserService userService;



}
