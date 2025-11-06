package org.example.usermanagement.dtos;

import lombok.Data;

@Data
public class LoginDto {
    private String emailId;
    private String password;
}
