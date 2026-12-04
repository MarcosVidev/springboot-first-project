package com.example.course.resources;

import com.example.course.entities.User;
import lombok.Builder;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

//Controller e Resource é a mesma coisa!!
@RestController
@RequestMapping("/v1/users")
@Builder
public class UserResource {
    @GetMapping
    public ResponseEntity<User> findAll() {
        return ResponseEntity.ok().body(new User());
    }
}
