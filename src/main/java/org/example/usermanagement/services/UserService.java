package org.example.usermanagement.services;

import org.example.usermanagement.dtos.LoginDto;
import org.example.usermanagement.models.Token;

public interface UserService {
    Token login(String emailId, String password);
}
