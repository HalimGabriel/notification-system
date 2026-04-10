package com.Halim.notification_system.controller;

import com.Halim.notification_system.dto.AuthRequest;
import com.Halim.notification_system.dto.AuthResponse;
import com.Halim.notification_system.model.User;
import com.Halim.notification_system.repository.UserRepository;
import com.Halim.notification_system.service.JwtService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtService jwtService;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody AuthRequest request) {
        User user = userRepository.findByEmail(request.getEmail())
                .orElse(null);
        if (user == null) {
            return ResponseEntity.status(401).body("Usuário não encontrado");
        }
        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            return  ResponseEntity.status(401).body("Senha incorreta");
        }

        String token = jwtService.generateToken(user.getEmail());

        AuthResponse response = new AuthResponse();
        response.setToken(token);
        return ResponseEntity.ok(response);
    }



}
