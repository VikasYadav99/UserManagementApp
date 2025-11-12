package org.example.usermanagement.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class EmailDto {
    private String emailId;
    private String subject;
    private String message;
}
