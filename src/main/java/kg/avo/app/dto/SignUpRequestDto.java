package kg.avo.app.dto;

import lombok.Data;

@Data
public class SignUpRequestDto {
    private String username;
    private String password;
    private String phone;
    private String email;
}
