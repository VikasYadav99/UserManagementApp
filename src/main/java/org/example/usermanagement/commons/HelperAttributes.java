package org.example.usermanagement.commons;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.MacAlgorithm;
import org.springframework.context.annotation.Bean;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;

@Component
public class HelperAttributes {
    @Bean
    public SecretKey jwtSecret() {
        MacAlgorithm algo = Jwts.SIG.HS256;
        return algo.key().build();
    }
}
