package org.example.usermanagement.models;

import jakarta.persistence.Entity;
import lombok.Data;

@Data
@Entity
public class Token extends BaseModel{
    private String keyString;
    private String emailId;
    private Long expiryTime;

    public Token(){}

    public Token(String key){
        this.keyString = key;
    }

    public Token(String key, String emailId, Long expiryTime){
        this.keyString = key;
        this.emailId = emailId;
        this.expiryTime = expiryTime;
    }
}
