package com.hector.forge.mssecproducts.service;

import com.hector.forge.mssecproducts.dto.UserRequestDTO;
import com.hector.forge.mssecproducts.dto.UserResponseDTO;
import com.hector.forge.mssecproducts.model.User;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public interface UserCrudService {
    List<UserResponseDTO> findAllUsers();
    List<UserResponseDTO> findAllUsersActive();
    UserResponseDTO findById(Long id);
    UserResponseDTO update(Long id, UserRequestDTO user);
    UserResponseDTO save(UserRequestDTO user);
    void deleteById(Long id);
}
