package org.example.usermanagement.services;

import com.fasterxml.jackson.core.JsonProcessingException;
import org.example.usermanagement.dtos.LoginDto;
import org.example.usermanagement.dtos.UserDto;
import org.example.usermanagement.exceptions.UserException;
import org.example.usermanagement.models.Token;

import java.util.List;

public interface UserService {
    Token login(String emailId, String password) throws UserException;
    Boolean signUp(String emailId, String password, String firstName, String lastName) throws UserException, JsonProcessingException;
    List<UserDto> getAllUsers() throws UserException;
    Boolean validate(String token) throws UserException;
}
