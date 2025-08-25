package com.hector.forge.mssecproducts.service.impl;

import com.hector.forge.mssecproducts.dto.UserRequestDTO;
import com.hector.forge.mssecproducts.dto.UserResponseDTO;
import com.hector.forge.mssecproducts.exception.ResourceNotFoundException;
import com.hector.forge.mssecproducts.exception.UserAlreadyExistsException;
import com.hector.forge.mssecproducts.mapper.UserMapper;
import com.hector.forge.mssecproducts.model.User;
import com.hector.forge.mssecproducts.repositories.UserRepository;
import com.hector.forge.mssecproducts.service.UserCrudService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserCrudServiceImpl implements UserCrudService {

    private final UserRepository userRepository;

    @Override
    @Transactional(readOnly = true)
    public List<UserResponseDTO> findAllUsers() {
        return userRepository.findAll().stream()
                .map(UserMapper::toUserResponseDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<UserResponseDTO> findAllUsersActive() {
        return userRepository.findAllByIsActiveTrue().stream()
                .map(UserMapper::toUserResponseDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public UserResponseDTO findById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("No se encontró el usuario con el ID " + id));
        return UserMapper.toUserResponseDto(user);
    }

    @Override
    @Transactional
    public UserResponseDTO update(Long id, UserRequestDTO userRequestDTO) {
        User userToUpdate = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("No se encontró el usuario con el ID " + id));

        userToUpdate.setName(userRequestDTO.name());
        userToUpdate.setSurname(userRequestDTO.surname());
        userToUpdate.setDni(userRequestDTO.dni());
        userToUpdate.setPhone(userRequestDTO.phone());
        userToUpdate.setEmail(userRequestDTO.email());
        userToUpdate.setPassword(userRequestDTO.password());

        User updatedUser = userRepository.save(userToUpdate);
        return UserMapper.toUserResponseDto(updatedUser);
    }

    @Override
    @Transactional
    public UserResponseDTO save(UserRequestDTO userRequestDTO) {
        if (userRepository.findByEmail(userRequestDTO.email()).isPresent()) {
            throw new UserAlreadyExistsException("Ya existe un usuario con el email " + userRequestDTO.email());
        }

        User newUser = UserMapper.toUserEntity(userRequestDTO);
        User savedUser = userRepository.save(newUser);

        return UserMapper.toUserResponseDto(savedUser);
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        if (!userRepository.existsById(id)) {
            throw new ResourceNotFoundException("No se encontró el usuario con el ID " + id);
        }
        userRepository.deleteById(id);
    }
}