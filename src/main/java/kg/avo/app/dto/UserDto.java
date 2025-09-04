package kg.avo.app.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Data
public class UserDto {

    private Long id;
    private String username;
    private String phone;
    private String email;
    private Integer bonusBalance;
}
