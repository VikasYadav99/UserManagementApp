package org.example.usermanagement.services;

import org.example.usermanagement.models.Token;
import org.example.usermanagement.repositories.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService{
    private UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository){
        this.userRepository = userRepository;
    }

    @Override
    public Token login(String emailId, String password) {
        return null;
    }
}
