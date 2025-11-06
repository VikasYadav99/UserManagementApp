package org.example.usermanagement.dtos;

import lombok.Data;

@Data
public class SignUpDto {
    private String emailId;
    private String password;
    private String firstName;
    private String lastName;
}
