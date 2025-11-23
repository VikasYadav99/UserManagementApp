package org.example.usermanagement.commons;

import io.jsonwebtoken.Jwts;
import org.example.usermanagement.exceptions.UserException;
import org.example.usermanagement.models.Token;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;
import java.util.Map;

@Component(value = "jwtTokenManager")
public class JWTTokenManager implements TokenManager{
    private SecretKey secretKey;

    public JWTTokenManager(SecretKey secretKey) {
        this.secretKey = secretKey;
    }

    @Override
    public Token generateToken(String emailId) {
        Map<String, Object> claims = Map.of("emailId", emailId, "expiry", new Date(System.currentTimeMillis() + 1000L * 60 * 1), "iss", "mywesite.com");

        return new Token(Jwts.builder().claims(claims)
                .signWith(secretKey)
                .compact());
    }

    @Override
    public String getEmailIdFromToken(String token) throws UserException {
        try {
            return Jwts.parser()
                    .verifyWith(secretKey)
                    .build()
                    .parseSignedClaims(token)
                    .getPayload()
                    .get("emailId", String.class);
        } catch (Exception e) {
            throw new UserException("Invalid token");
        }
    }

    @Override
    public Boolean validateToken(String token) {
        try {
            Long expiry = Jwts.parser()
                    .verifyWith(secretKey)
                    .build()
                    .parseSignedClaims(token)
                    .getPayload()
                    .get("expiry", Long.class);
            return expiry >= System.currentTimeMillis();
        } catch (Exception e) {
            return false;
        }
    }
}
