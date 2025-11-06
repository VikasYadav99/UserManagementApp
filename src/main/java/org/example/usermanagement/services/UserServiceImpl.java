package org.example.usermanagement.services;

import org.example.usermanagement.exceptions.UserException;
import org.example.usermanagement.models.Token;
import org.example.usermanagement.models.User;
import org.example.usermanagement.repositories.UserRepository;
import org.springframework.stereotype.Service;

import javax.swing.text.html.Option;
import java.util.Optional;

@Service
public class UserServiceImpl implements UserService {
    private UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public Token login(String emailId, String password) throws UserException{
        return null;
    }

    @Override
    public Boolean signUp(String emailId, String password, String firstName, String lastName) throws UserException {
        if(checkNull(emailId))  throw new UserException("Email Id is required");
        if(checkNull(password)) throw new UserException("Password is required");
        if(checkNull(firstName)) throw new UserException("First Name is required");
        if(checkNull(lastName))  throw new UserException("Last Name is required");

        Optional<User> userOpt = userRepository.findByEmailId(emailId);
        if(userOpt.isPresent()) throw new UserException("User already exists");

        User user = new User();
        user.setEmailId(emailId);
        user.setFirstName(firstName);
        user.setLastName(lastName);
        user.setPassword(password);

        user = userRepository.save(user);
        return user != null;
    }

    public boolean checkNull(Object obj) {
        return obj == null;
    }

}
