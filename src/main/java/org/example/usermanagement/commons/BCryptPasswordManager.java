package org.example.usermanagement.commons;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class BCryptPasswordManager implements PasswordManager{
    private BCryptPasswordEncoder encoder;

    public BCryptPasswordManager(BCryptPasswordEncoder encoder) {
        this.encoder = encoder;
    }

    @Override
    public String encryptPassword(String password) {
        return encoder.encode(password);
    }

    @Override
    public Boolean validatePassword(String password, String encryptedPassword) {
        return encoder.matches(password, encryptedPassword);
    }
}
