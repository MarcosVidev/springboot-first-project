package com.example.course.services;

import com.example.course.entities.User;
import com.example.course.repositories.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {
    private final UserRepository userRepository;
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;}
    public List<User> findAll() {
        return userRepository.findAll();
    }
    public User findById(Long Id){
        Optional<User> user = userRepository.findById(Id);
        return user.get();
    }
}
