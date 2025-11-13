package org.example.usermanagement.commons;

import org.example.usermanagement.exceptions.UserException;
import org.example.usermanagement.models.Token;

public interface TokenManager {
    Token generateToken(String emailId);
    String getEmailIdFromToken(String token) throws UserException;
    Boolean validateToken(String token) throws UserException;
}
