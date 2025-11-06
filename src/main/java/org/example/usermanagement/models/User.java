package org.example.usermanagement.models;

import jakarta.persistence.Entity;

@Entity(name = "users")
public class User extends BaseModel{
    private String emailId;
    private String password;
    private String firstName;
    private String lastName;
}
