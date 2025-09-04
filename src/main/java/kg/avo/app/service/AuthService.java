package kg.avo.app.service;

import kg.avo.app.dto.*;

public interface AuthService {
    void signUp(SignUpRequestDto requestDto);
    String sendCode(String phone);
    boolean verifyCode(AuthRequest request);
    AuthResponseDto authenticate(SignInRequestDto requestDto);
    SignInResponse signIn(SignInRequestDto request);


}
