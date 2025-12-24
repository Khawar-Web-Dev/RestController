package com.example.RestController.controller;

import com.example.RestController.model.User;
import com.example.RestController.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@RestController
@RequestMapping("/users")
public class HomeController {
    private final UserService userService;
    private static final Logger log = LoggerFactory.getLogger(HomeController.class);

    public HomeController(UserService userService){
        this.userService = userService;
    }

    @PostMapping("/add")
    public ResponseEntity<?> addUsers(@RequestBody User user) {
        if(user.getId() != null) {
            return ResponseEntity
                    .badRequest()
                    .body("Id must not be provided when creating a user");
        }
        User savedUser = userService.saveUser(user);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedUser);
    }

    @PostMapping("/get-users")
    public List<User> users() {
        return userService.getAllUsers();
    }
}
