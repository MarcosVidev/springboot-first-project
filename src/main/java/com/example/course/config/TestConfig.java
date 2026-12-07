package com.example.course.config;

import com.example.course.entities.User;
import com.example.course.repositories.UserRepository;
import lombok.Builder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;
import java.util.List;

@RestController
@Configuration
@Profile("test")
public class TestConfig implements CommandLineRunner {
    private final UserRepository userRepository;
    public TestConfig(UserRepository userRepository) {
        this.userRepository = userRepository;
    }
    @Override
    public void run(String... args) throws Exception {
        User user = User.builder()
                .id(null)
                .name("Maria")
                .email("maria@gmail.com")
                .password("12345")
                .phone("97777777")
                .build();
        User user2 = User.builder()
                .id(null)
                .name("Alex")
                .email("alex@gmail.com")
                .password("12345")
                .phone("98888888")
                .build();
        userRepository.saveAll(Arrays.asList(user, user2));//Returns an unmodifiable list containing two elements.
    }
}
