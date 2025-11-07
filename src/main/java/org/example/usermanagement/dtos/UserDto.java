package org.example.usermanagement.dtos;

import lombok.Data;
import org.example.usermanagement.models.User;

@Data
public class UserDto {
    private String emailId;
    private String firstName;
    private String lastName;

    public static UserDto fromUser(User user){
        UserDto dto = new UserDto();
        dto.setEmailId(user.getEmailId());
        dto.setFirstName(user.getFirstName());
        dto.setLastName(user.getLastName());
        return dto;
    }
}
