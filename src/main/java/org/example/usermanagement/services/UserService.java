package org.example.usermanagement.services;

import org.example.usermanagement.dtos.LoginDto;
import org.example.usermanagement.exceptions.UserException;
import org.example.usermanagement.models.Token;

public interface UserService {
    Token login(String emailId, String password) throws UserException;
    Boolean signUp(String emailId, String password, String firstName, String lastName) throws UserException;
}
