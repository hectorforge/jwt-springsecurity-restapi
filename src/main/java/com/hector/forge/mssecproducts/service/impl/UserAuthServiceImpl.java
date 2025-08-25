package com.hector.forge.mssecproducts.service.impl;

import com.hector.forge.mssecproducts.dto.LoginRequestDTO;
import com.hector.forge.mssecproducts.dto.AuthResponseDTO;
import com.hector.forge.mssecproducts.dto.RegisterRequestDTO;
import com.hector.forge.mssecproducts.dto.ResponseDTO;
import com.hector.forge.mssecproducts.jwt.JwtUtil;
import com.hector.forge.mssecproducts.model.Rol;
import com.hector.forge.mssecproducts.model.User;
import com.hector.forge.mssecproducts.repositories.RolRepository;
import com.hector.forge.mssecproducts.repositories.UserRepository;
import com.hector.forge.mssecproducts.service.UserAuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class UserAuthServiceImpl implements UserAuthService {

    private final UserRepository userRepository;
    private final RolRepository rolRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    @Override
    public AuthResponseDTO login(LoginRequestDTO authRequestDTO) {
        User user = userRepository.findByEmail(authRequestDTO.email())
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!user.isActive()) {
            throw new RuntimeException("User account is deactivated.");
        }

        if (!passwordEncoder.matches(authRequestDTO.password(), user.getPassword())) {
            throw new RuntimeException("Password does not match");
        }

        String token = jwtUtil.generateToken(user.getId(), user.getName(), user.getRol().getName(), user.getEmail());
        long expiresIn = jwtUtil.getExpirationSeconds();

        AuthResponseDTO.UserSummaryDTO userSummary = new AuthResponseDTO.UserSummaryDTO(
                user.getId(),
                user.getEmail(),
                user.getRol().getName()
        );

        return new AuthResponseDTO(
                token,
                expiresIn,
                userSummary
        );
    }

    @Override
    @Transactional
    public ResponseDTO register(RegisterRequestDTO registerRequestDTO) {
        if (userRepository.findByEmail(registerRequestDTO.email()).isPresent()) {
            throw new RuntimeException("User with this email already exists");
        }

        Rol rol = rolRepository.findByName("USER")
                .orElseThrow(() -> new RuntimeException("Default role 'USER' not found. Please ensure it exists."));

        if (registerRequestDTO.rol() != null && !registerRequestDTO.rol().isEmpty()) {
            rol = rolRepository.findByName(registerRequestDTO.rol())
                    .orElseThrow(() -> new RuntimeException("Specified role '" + registerRequestDTO.rol() + "' not found."));
        }

        User userSaved = User.builder()
                .name(registerRequestDTO.name())
                .surname(registerRequestDTO.surname())
                .dni(registerRequestDTO.dni())
                .email(registerRequestDTO.email())
                .phone(registerRequestDTO.phone())
                .rol(rol)
                .password(passwordEncoder.encode(registerRequestDTO.password()))
                .isActive(true)
                .build();
        userRepository.save(userSaved);

        return new ResponseDTO(
                200,
                "Usuario registrado con el email " + userSaved.getEmail(),
                LocalDateTime.now()
        );
    }

    @Override
    @Transactional
    public ResponseDTO desactivate(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User with ID " + userId + " not found."));

        if (!user.isActive()) {
            throw new RuntimeException("User with ID " + userId + " is already deactivated.");
        }

        user.setActive(false);
        userRepository.save(user);

        return new ResponseDTO(
                200,
                "Usuario con el id  " + user.getId() + " desactivado",
                LocalDateTime.now()
        );
    }

    @Override
    @Transactional
    public ResponseDTO activate(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User with ID " + userId + " not found."));

        if (user.isActive()) {
            throw new RuntimeException("User with ID " + userId + " is already active.");
        }

        user.setActive(true);
        userRepository.save(user);

        return new ResponseDTO(
                200,
                "Usuario con el id  " + user.getId() + " activado",
                LocalDateTime.now()
        );
    }

    @Override
    public User getCurrentLoggedUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String email = authentication.getName();

        User user = userRepository.findByEmail(email)
                .orElseThrow(()-> new RuntimeException("Currently logged in user with email " + email + " not found in database."));
        return user;
    }
}