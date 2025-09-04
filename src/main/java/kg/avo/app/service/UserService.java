package kg.avo.app.service;

import kg.avo.app.dto.RegisterRequest;
import kg.avo.app.dto.UserDto;
import java.util.List;

public interface UserService {

    List<UserDto> getAllUsers();
    UserDto createUser(UserDto userDto);
    UserDto addBonus(Long userId, int amount);
    UserDto findByPhone(String phone);
    UserDto register(RegisterRequest request);
    void deleteUser(Long id);

}
