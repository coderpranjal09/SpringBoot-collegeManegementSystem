package com.postgres.postgre.controller;

import com.postgres.postgre.dto.LoginRequestDto;
import com.postgres.postgre.dto.LoginResponseDto;
import com.postgres.postgre.dto.SignUpRequestDto;
import com.postgres.postgre.dto.SignUpResponseDto;
import com.postgres.postgre.security.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RequiredArgsConstructor
@RestController
@RequestMapping("/auth")
public class AuthController {
    private final AuthService authService;
    @PostMapping("/login")

    public ResponseEntity<LoginResponseDto> doLogin( @RequestBody LoginRequestDto loginRequestDto){
        return ResponseEntity.ok(authService.login(loginRequestDto));
    }

    @PostMapping("/sign-up")
    public ResponseEntity<SignUpResponseDto>singUp(@RequestBody SignUpRequestDto signUpRequestDto){
        return ResponseEntity.ok(authService.signIn(signUpRequestDto));
    }
}
