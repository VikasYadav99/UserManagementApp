package org.example.usermanagement.services;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtParser;
import io.jsonwebtoken.Jwts;
import org.example.usermanagement.commons.TokenManager;
import org.example.usermanagement.dtos.EmailDto;
import org.example.usermanagement.dtos.UserDto;
import org.example.usermanagement.exceptions.UserException;
import org.example.usermanagement.models.Token;
import org.example.usermanagement.models.User;
import org.example.usermanagement.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import javax.swing.text.html.Option;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class UserServiceImpl implements UserService {
    private UserRepository userRepository;
    private SecretKey secretKey;
    private KafkaTemplate<String, String> kafkaTemplate;
    private ObjectMapper objectMapper;
    private TokenManager tokenManager;

    public UserServiceImpl(UserRepository userRepository,
                           SecretKey secretKey,
                           KafkaTemplate<String, String> kafkaTemplate,
                           ObjectMapper objectMapper,
                           @Qualifier("jwtTokenManager") TokenManager tokenManager) {
        this.userRepository = userRepository;
        this.secretKey = secretKey;
        this.kafkaTemplate = kafkaTemplate;
        this.objectMapper = objectMapper;
        this.tokenManager = tokenManager;
    }

    private void lodgeEmail(User user) throws JsonProcessingException {
        EmailDto data = new EmailDto(user.getEmailId(), "Welcome Email", "Hello " + user.getFirstName() + ",\n\t" + "Welcome to our site");
        kafkaTemplate.send("welcomeEmail", objectMapper.writeValueAsString(data));
    }

    @Override
    public Token login(String emailId, String password) throws UserException{
        if(checkNull(emailId))  throw new UserException("Email Id is required");
        if(checkNull(password)) throw new UserException("Password is required");

        Optional<User> userOpt = userRepository.findByEmailId(emailId);

        if(!userOpt.isPresent()) throw new UserException("User not found");
        if(!userOpt.get().getPassword().equals(password)) throw new UserException("Invalid credentials");

        return tokenManager.generateToken(emailId);
    }

    @Override
    public Boolean signUp(String emailId, String password, String firstName, String lastName) throws UserException, JsonProcessingException {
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
        lodgeEmail(user);
        return user != null;
    }

    public boolean checkNull(Object obj) {
        return obj == null;
    }

    @Override
    public List<UserDto> getAllUsers(){
        List<User> users = userRepository.findAll();
        return users.stream().map(UserDto::fromUser).toList();
    }

    @Override
    public Boolean validate(String token) throws UserException{
        return tokenManager.validateToken(token);
    }

}
