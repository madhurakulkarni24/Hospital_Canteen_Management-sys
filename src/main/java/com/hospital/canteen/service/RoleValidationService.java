package com.hospital.canteen.service;

import com.hospital.canteen.entity.User;
import com.hospital.canteen.entity.enums.UserRole;
import com.hospital.canteen.exception.AccessDeniedException;
import com.hospital.canteen.exception.ResourceNotFoundException;
import com.hospital.canteen.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class RoleValidationService {

    private final UserRepository userRepository;

    public User requireUser(Long userId) {
        return userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + userId));
    }

    public User requireRole(Long userId, UserRole role) {
        User user = requireUser(userId);
        if (user.getRole() != role) {
            throw new AccessDeniedException("Operation requires role: " + role);
        }
        return user;
    }
}
