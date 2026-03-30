package com.test2.controller;

import com.test2.controller.dto.SignInRequest;
import com.test2.controller.dto.SignUpRequest;
import com.test2.dao.entity.UserEntity;
import com.test2.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("api/v1/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthService authService;

    @PostMapping("/sign/up")
    public ResponseEntity<Void> signUp(@RequestBody SignUpRequest request){
        authService.signUp(request);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/user/{id}")
    public ResponseEntity<UserEntity> getUser(@PathVariable UUID id){

        return ResponseEntity.ok(authService.getUser(id));
    }

    @PostMapping("/sign/in")
    public ResponseEntity<String> signIn(@RequestBody SignInRequest request){
        return ResponseEntity.ok(
                authService.signIn(request));
    }
}
