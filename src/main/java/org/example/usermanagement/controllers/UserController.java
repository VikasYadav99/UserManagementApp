package org.example.usermanagement.controllers;

import org.example.usermanagement.dtos.LoginDto;
import org.example.usermanagement.models.Token;
import org.example.usermanagement.services.UserService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/users")
public class UserController {
    private UserService userService;

    public UserController(UserService userService){
        this.userService = userService;
    }

    @PostMapping("/login")
    public Token login(@RequestBody LoginDto data){
        return userService.login(data.getEmailId(), data.getPassword());
    }


}
