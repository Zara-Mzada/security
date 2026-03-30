package com.test2.service;

import com.test2.controller.dto.SignInRequest;
import com.test2.controller.dto.SignUpRequest;
import com.test2.dao.entity.UserEntity;
import com.test2.dao.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final UserRepository userRepository;
    private final BCryptPasswordEncoder passwordEncoder;
    private final JWTService jwtService;

    public void signUp(SignUpRequest request){
        var userEntity = userRepository.findByUsername(request.getUsername());

        if(userEntity.isPresent()){
            throw new RuntimeException("user already reistereed");
        }
        try{
            userRepository.save(
                    UserEntity.builder()
                            .dob(request.getDob())
                            .password(passwordEncoder.encode(request.getPassword()))
                            .username(request.getUsername())
                            .build()
            );
        } catch (RuntimeException e){
            throw new RuntimeException(e);
        }
    }

    public String signIn(SignInRequest request){
        var user = userRepository.findByUsername(
                request.getUsername()
        ).orElseThrow(()-> new RuntimeException("user not found!"));

        if(!passwordEncoder.matches(request.getPassword(), user.getPassword())){
            throw new RuntimeException("user not found");
        }
        return jwtService.generateToken(user);
    }

    public UserEntity getUser(UUID id){
        return userRepository.findById(id).orElseThrow(()->new RuntimeException("not founddd"));
    }
}
