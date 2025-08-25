package com.hector.forge.mssecproducts.controller;

import com.hector.forge.mssecproducts.dto.LoginRequestDTO;
import com.hector.forge.mssecproducts.dto.AuthResponseDTO;
import com.hector.forge.mssecproducts.dto.RegisterRequestDTO;
import com.hector.forge.mssecproducts.dto.ResponseDTO;
import com.hector.forge.mssecproducts.service.UserAuthService;
import com.hector.forge.mssecproducts.model.User;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class UserAuthController {

    private final UserAuthService userAuthService;

    @PostMapping("/login")
    public ResponseEntity<AuthResponseDTO> login(@RequestBody LoginRequestDTO authRequestDTO) {
        AuthResponseDTO response = userAuthService.login(authRequestDTO);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/register")
    public ResponseEntity<ResponseDTO> register(@RequestBody RegisterRequestDTO registerRequestDTO) {
        ResponseDTO response = userAuthService.register(registerRequestDTO);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @PutMapping("/desactivate/{userId}")
    public ResponseEntity<ResponseDTO> desactivate(@PathVariable Long userId) {
        ResponseDTO response = userAuthService.desactivate(userId);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @PutMapping("/activate/{userId}")
    public ResponseEntity<ResponseDTO> activate(@PathVariable Long userId) {
        ResponseDTO response = userAuthService.activate(userId);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @GetMapping("/me")
    public ResponseEntity<User> getCurrentLoggedUser() {
        User user = userAuthService.getCurrentLoggedUser();
        return ResponseEntity.ok(user);
    }

    @GetMapping("/me/rol")
    public Map<String, Object> getRolCurrentLoggedUser() {
        Map<String, Object> response = new HashMap<>();
        User user = userAuthService.getCurrentLoggedUser();
        response.put("rol", user.getRol().getName());
        return response;
    }
}