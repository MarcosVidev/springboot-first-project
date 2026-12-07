package com.example.course.resources;

import com.example.course.entities.User;
import com.example.course.services.UserService;
import lombok.Builder;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Optional;

//Controller e Resource é a mesma coisa!!
@RestController
@RequestMapping("/v1/users")
@Builder
public class UserResource {
    private final UserService userService;
    public UserResource(UserService userService){
        this.userService = userService;
    }
    @GetMapping
    public ResponseEntity<List<User>> findAll() {
        List<User> users = userService.findAll();
        return ResponseEntity.ok().body(users);
    }
    @GetMapping(value  = "/{Id}")
    public ResponseEntity<User> findById(@PathVariable Long Id){
        User user = userService.findById(Id);
        return ResponseEntity.ok().body(user);
    }
}
