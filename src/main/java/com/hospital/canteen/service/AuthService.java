package com.hospital.canteen.service;

import com.hospital.canteen.dto.AuthDtos;
import com.hospital.canteen.entity.User;
import com.hospital.canteen.exception.InvalidOperationException;
import com.hospital.canteen.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;

    public AuthDtos.AuthResponse register(AuthDtos.RegisterRequest request) {
        userRepository.findByEmail(request.getEmail()).ifPresent(user -> {
            throw new InvalidOperationException("Email already registered");
        });

        User user = new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(request.getPassword());
        user.setRole(request.getRole());
        User saved = userRepository.save(user);

        return toAuthResponse(saved, "User registered successfully");
    }

    public AuthDtos.AuthResponse login(AuthDtos.LoginRequest request) {
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new InvalidOperationException("Invalid email or password"));

        if (!user.getPassword().equals(request.getPassword())) {
            throw new InvalidOperationException("Invalid email or password");
        }
        return toAuthResponse(user, "Login successful");
    }

    private AuthDtos.AuthResponse toAuthResponse(User user, String message) {
        AuthDtos.AuthResponse response = new AuthDtos.AuthResponse();
        response.setUserId(user.getId());
        response.setName(user.getName());
        response.setEmail(user.getEmail());
        response.setRole(user.getRole());
        response.setMessage(message);
        return response;
    }
}
