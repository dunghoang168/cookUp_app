package com.example.cookup_be.service;

import com.example.cookup_be.model.User;
import com.example.cookup_be.repository.UserRepository;
import com.example.cookup_be.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public String register(String name, String email, String password) {
        if (userRepository.findByEmail(email).isPresent())
            throw new RuntimeException("Email đã tồn tại");

        User user = User.builder()
                .name(name)
                .email(email)
                .password(passwordEncoder.encode(password))
                .build();

        userRepository.save(user);
        return jwtService.generateToken(email);
    }

    public String login(String email, String password) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Email không tồn tại"));

        if (!passwordEncoder.matches(password, user.getPassword()))
            throw new RuntimeException("Sai mật khẩu");

        return jwtService.generateToken(email);
    }
}
