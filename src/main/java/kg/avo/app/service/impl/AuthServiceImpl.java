package kg.avo.app.service.impl;

import kg.avo.app.config.JwtUtil;
import kg.avo.app.dto.*;
import kg.avo.app.model.User;
import kg.avo.app.model.VerificationCode;
import kg.avo.app.repository.UserRepository;
import kg.avo.app.repository.VerificationCodeRepository;
import kg.avo.app.service.AuthService;
import kg.avo.app.service.thirdparty.SmsSender;
import kg.avo.app.service.thirdparty.TelegramSender;
import kg.avo.app.service.thirdparty.WhatsappSender;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.Objects;
import java.util.Random;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final AuthenticationManager authenticationManager;
    private final org.springframework.security.core.userdetails.UserDetailsService userDetailsService;
    private final JwtUtil jwtUtil;
    private final VerificationCodeRepository verificationCodeRepository;
    private final SmsSender smsSender;
    private final TelegramSender telegramSender;
    private final WhatsappSender whatsappSender;
    private final PasswordEncoder passwordEncoder;
    private final UserRepository userRepository;

    @Override
    public SignInResponse signIn(SignInRequestDto request) {
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword()));
            var ud = userDetailsService.loadUserByUsername(request.getUsername());
            String token = jwtUtil.generateToken(ud.getUsername());
            return new SignInResponse(token);
    }

    @Override
    public AuthResponseDto authenticate(SignInRequestDto dto) {
        try {
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(dto.getUsername(), dto.getPassword())
            );
        } catch (org.springframework.security.core.AuthenticationException ex) {
            throw new RuntimeException("Неверный логин/пароль");
        }
        var ud = userDetailsService.loadUserByUsername(dto.getUsername());
        String token = jwtUtil.generateToken(ud.getUsername());
        return AuthResponseDto.builder().token(token).build();
    }

    @Override
    public void signUp(SignUpRequestDto requestDto) {
        if (Objects.isNull(requestDto.getPhone()) || requestDto.getPhone().isEmpty()) {
            throw new IllegalArgumentException("Phone number cannot be null or empty");
        }
        if (Objects.isNull(requestDto.getEmail()) || requestDto.getEmail().isEmpty()) {
            throw new IllegalArgumentException("Email cannot be null or empty");
        }

        User user = new User();
        user.setUsername(requestDto.getUsername());
        user.setPassword(passwordEncoder.encode(requestDto.getPassword()));
        user.setPhone(requestDto.getPhone());
        user.setEmail(requestDto.getEmail());
        userRepository.save(user);
    }

    public String sendCodeToMessenger(String phone, String channel) {
        String code = String.format("%04d", new Random().nextInt(10000));
        VerificationCode entity = VerificationCode.builder()
                .phone(phone)
                .code(code)
                .expiresAt(LocalDateTime.now().plusMinutes(5))
                .used(false)
                .build();
        verificationCodeRepository.save(entity);

        switch (channel.toLowerCase()) {
            case "Telegram":
                telegramSender.send(phone, "Ваш код для Telegram: " + code);
                break;
            case "Whatsapp":
                whatsappSender.send(phone, "Ваш код для Whatsapp: " + code);
                break;
            default:
                smsSender.send(phone, "Ващ код: " + code);
        }
        return code;
    }

    @Override
    public String sendCode(String phone) {
        String code = String.format("%04d", new Random().nextInt(10000));
        VerificationCode entity = VerificationCode.builder()
                .phone(phone)
                .code(code)
                .expiresAt(LocalDateTime.now().plusMinutes(5))
                .used(false)
                .build();
        verificationCodeRepository.save(entity);
        smsSender.send(phone, "Ваш код: " + code);
        return code;
    }

    @Override
    public boolean verifyCode(AuthRequest request) {
        VerificationCode vc = verificationCodeRepository
                .findTopByPhoneAndUsedFalseOrderByIdDesc(request.getPhone())
                .orElseThrow(() -> new RuntimeException("Код не найден"));
        if (vc.getExpiresAt().isBefore(LocalDateTime.now())) throw new RuntimeException("Код истёк");
        boolean ok = vc.getCode().equals(request.getCode());
        if (ok) { vc.setUsed(true); verificationCodeRepository.save(vc); }
        return ok;
        }

}
