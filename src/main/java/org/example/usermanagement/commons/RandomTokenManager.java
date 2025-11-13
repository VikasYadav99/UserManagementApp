package org.example.usermanagement.commons;

import org.example.usermanagement.exceptions.UserException;
import org.example.usermanagement.models.Token;
import org.example.usermanagement.models.User;
import org.example.usermanagement.repositories.TokenRepository;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component(value = "randomTokenManager")
public class RandomTokenManager implements TokenManager{
    private TokenRepository tokenRepository;

    public RandomTokenManager(TokenRepository tokenRepository) {
        this.tokenRepository = tokenRepository;
    }

    @Override
    public Token generateToken(String emailId) {
        String tokenString = UUID.randomUUID().toString();
        Token token = new Token(tokenString, emailId, System.currentTimeMillis() + 1000L * 60);
        return tokenRepository.save(token);
    }
    
    @Override
    public String getEmailIdFromToken(String tokenString) throws UserException{
        Token token = tokenRepository.findByKeyString(tokenString).orElseThrow(() -> new UserException("Invalid token"));
        return token.getEmailId();
    }
    
    @Override
    public Boolean validateToken(String token) throws UserException {
        Token tokenObj = tokenRepository.findByKeyString(token).orElseThrow(() -> new UserException("Invalid Token"));
        return tokenObj.getExpiryTime() >= System.currentTimeMillis();
    }
}
