package org.example.usermanagement.controllers;

import com.fasterxml.jackson.core.JsonProcessingException;
import org.example.usermanagement.dtos.LoginDto;
import org.example.usermanagement.dtos.SignUpDto;
import org.example.usermanagement.dtos.SingUpResponseDto;
import org.example.usermanagement.dtos.UserDto;
import org.example.usermanagement.exceptions.UserException;
import org.example.usermanagement.models.Token;
import org.example.usermanagement.models.User;
import org.example.usermanagement.services.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {
    private UserService userService;

    public UserController(UserService userService){
        this.userService = userService;
    }

    @PostMapping("/login")
    public Token login(@RequestBody LoginDto data) throws UserException {
        return userService.login(data.getEmailId(), data.getPassword());
    }

    @PostMapping("/signUp")
    public SingUpResponseDto signUp(@RequestBody SignUpDto data) throws UserException, JsonProcessingException {
        SingUpResponseDto response = new SingUpResponseDto();
        Boolean status = userService.signUp(data.getEmailId(), data.getPassword(), data.getFirstName(), data.getLastName());
        response.setStatus(status);
        return response;
    }

    @GetMapping("/all")
    public List<UserDto> getAllUsers() throws UserException{
        return userService.getAllUsers();
    }

    @GetMapping("/validate")
    public Boolean validate(@RequestHeader("Authorization") String token) throws UserException{
        return userService.validate(token);
    }
}
