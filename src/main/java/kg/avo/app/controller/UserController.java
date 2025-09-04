package kg.avo.app.controller;

import kg.avo.app.dto.RegisterRequest;
import kg.avo.app.dto.UserDto;
import kg.avo.app.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("api/v1/users")
public class UserController {

    private final UserService userService;

    @GetMapping("/all")
    public List<UserDto> findAllUsers() {
        return userService.getAllUsers();
    }
    @PostMapping("/create-user")
    public UserDto create(@RequestBody UserDto dto) {
        return userService.createUser(dto);
    }
    @PostMapping("/{id}/bonus")
    public void addBonus(@PathVariable Long id, @RequestParam int amount) {
        userService.addBonus(id, amount);
    }
    @GetMapping("/by-phone")
    public UserDto byPhone(@RequestParam String phone) {
        return userService.findByPhone(phone);
    }
    @PostMapping("/register")
    public UserDto register(@RequestBody RegisterRequest request) {
        return userService.register(request);
    }
    @DeleteMapping("/{id}")
    public void removeUser(@PathVariable Long id) {
        userService.deleteUser(id);
    }
}
