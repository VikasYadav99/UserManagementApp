package org.example.usermanagement.models;

import jakarta.persistence.Entity;
import lombok.Data;

@Entity(name = "users")
@Data
public class User extends BaseModel{
    private String emailId;
    private String password;
    private String firstName;
    private String lastName;
}
