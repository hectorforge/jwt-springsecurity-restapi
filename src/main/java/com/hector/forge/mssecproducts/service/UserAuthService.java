package com.hector.forge.mssecproducts.service;

import com.hector.forge.mssecproducts.dto.LoginRequestDTO;
import com.hector.forge.mssecproducts.dto.AuthResponseDTO;
import com.hector.forge.mssecproducts.dto.RegisterRequestDTO;
import com.hector.forge.mssecproducts.dto.ResponseDTO;
import com.hector.forge.mssecproducts.model.User;
import org.springframework.stereotype.Component;

@Component
public interface UserAuthService {
    AuthResponseDTO login(LoginRequestDTO authRequestDTO);
    ResponseDTO register(RegisterRequestDTO registerRequestDTO);
    ResponseDTO desactivate(Long userId);
    ResponseDTO activate(Long userId);
    User getCurrentLoggedUser();
}