package kg.avo.app.controller;

import kg.avo.app.dto.*;
import kg.avo.app.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/sign-in")
    public ResponseEntity<AuthResponseDto> signIn(@RequestBody SignInRequestDto requestDto) {
        AuthResponseDto responseDto = authService.authenticate(requestDto);
        return ResponseEntity.ok(responseDto);

    }
    @PostMapping("/sign-up")
    public ResponseEntity<Void> signUp(@RequestBody SignUpRequestDto requestDto) {
        authService.signUp(requestDto);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/send-code")
    public ResponseEntity<String> sendCode(@RequestBody PhoneRequestDto request) {
        String code = authService.sendCode(request.getPhone());
        return ResponseEntity.ok(code);
    }

    @PostMapping("/verify-code")
    public ResponseEntity<String> verifyCode(@RequestBody AuthRequest request) {
        boolean isVerified = authService.verifyCode(request);
        if (isVerified) {
            return ResponseEntity.ok("true");
        } else {
            return ResponseEntity.badRequest().body("Неверный код.");
        }
    }
}
