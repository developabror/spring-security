package uz.app.springsecurity.payload;

import lombok.Data;

@Data
public class UserAuthDTO {
    private String username;
    private String password;
}
