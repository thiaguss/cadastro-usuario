package com.edu.cadastro_usuario.api.controller;

import com.edu.cadastro_usuario.api.dtos.UserRequestDTO;
import com.edu.cadastro_usuario.api.dtos.UserResponseDTO;
import com.edu.cadastro_usuario.business.service.UserService;
import com.edu.cadastro_usuario.domain.entities.UserEntity;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<UserResponseDTO> createUser(@Valid @RequestBody UserRequestDTO dto) {
        UserEntity user = UserEntity.builder()
                .name(dto.name())
                .email(dto.email())
                .telephone(dto.telephone())
                .build();

        UserEntity saved = service.saveUser(user);
        return ResponseEntity.status(201).body(toResponseDTO(saved));
    }

    @GetMapping
    public ResponseEntity<List<UserResponseDTO>> getAllUsers() {
        List<UserResponseDTO> list = service.findAllUsers()
                .stream()
                .map(this::toResponseDTO)
                .collect(Collectors.toList());
        return ResponseEntity.ok(list);
    }

    @GetMapping("/{email}")
    public ResponseEntity<UserResponseDTO> getUserByEmail(@PathVariable String email) {
        UserEntity user = service.findUserByEmail(email);
        return ResponseEntity.ok(toResponseDTO(user));
    }

    @PutMapping("/{id}")
    public ResponseEntity<UserResponseDTO> updateUser(@PathVariable Long id,
                                                      @Valid @RequestBody UserRequestDTO dto) {
        UserEntity updated = service.updateUser(id, dto);
        return ResponseEntity.ok(toResponseDTO(updated));
    }

    @DeleteMapping("/{email}")
    public ResponseEntity<Void> deleteUserByEmail(@PathVariable String email) {
        service.deleteUserByEmail(email);
        return ResponseEntity.noContent().build();
    }

    private UserResponseDTO toResponseDTO(UserEntity user) {
        return new UserResponseDTO(
                user.getId(),
                user.getName(),
                user.getEmail(),
                user.getTelephone()
        );
    }
}
