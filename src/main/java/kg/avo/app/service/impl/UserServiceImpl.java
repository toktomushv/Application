package kg.avo.app.service.impl;

import kg.avo.app.dto.RegisterRequest;
import kg.avo.app.dto.UserDto;
import kg.avo.app.model.User;
import kg.avo.app.repository.UserRepository;
import kg.avo.app.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    @Override
    public List<UserDto> getAllUsers() {
        return userRepository.findAll()
                .stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public UserDto createUser(UserDto userDto) {
        User user = toEntity(userDto);
        return toDto(userRepository.save(user));
    }

    @Override
    public UserDto addBonus(Long userId, int amount) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        user.setBonusBalance(user.getBonusBalance() + amount);
        return toDto(userRepository.save(user));
    }

    @Override
    public UserDto findByPhone(String phone) {
        User user = userRepository.findByPhone(phone)
                .orElseThrow(() -> new RuntimeException("User not found by phone"));
        return toDto(user);
    }

    @Override
    public UserDto register(RegisterRequest request) {
        userRepository.findByPhone(request.getPhone()).ifPresent(x -> { throw new RuntimeException("Phone already registered");});
        User user = User.builder()
                .username(request.getName())
                .phone(request.getPhone())
                .email(request.getEmail())
                .bonusBalance(0)
                .build();
        return toDto(userRepository.save(user));
    }

    @Override
    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }

    private UserDto toDto(User user) {
        return UserDto.builder()
                .id(user.getId())
                .username(user.getUsername())
                .phone(user.getPhone())
                .email(user.getEmail())
                .bonusBalance(user.getBonusBalance())
                .build();
    }

    private User toEntity(UserDto dto) {
        return User.builder()
                .id(dto.getId())
                .username(dto.getUsername())
                .phone(dto.getPhone())
                .email(dto.getEmail())
                .bonusBalance(dto.getBonusBalance() != null ? dto.getBonusBalance() : 0)
                .build();
    }
}
