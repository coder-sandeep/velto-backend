package org.example.velto.controllers;

import org.example.velto.entity.User;
import org.example.velto.service.UserService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/users")
public class UserController {

    private final UserService userService;


    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    public User createUser(@RequestBody User user){
        return userService.createUser(user);
    }

    @GetMapping
    public String hiUser(){
        return "Hi Sandeep!";
    }
}
