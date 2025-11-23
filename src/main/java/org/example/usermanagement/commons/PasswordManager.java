package org.example.usermanagement.commons;

public interface PasswordManager {
    String encryptPassword(String password);
    Boolean validatePassword(String password, String encryptedPassword);
}
