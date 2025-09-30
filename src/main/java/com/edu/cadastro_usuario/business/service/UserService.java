package com.edu.cadastro_usuario.business.service;

import com.edu.cadastro_usuario.api.dtos.UserRequestDTO;
import com.edu.cadastro_usuario.domain.entities.UserEntity;
import com.edu.cadastro_usuario.infrastructure.repositories.UserEntityRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserEntityRepository repository;

    public UserService(UserEntityRepository repository) {
        this.repository = repository;
    }

    // Criar usuário (valida e-mail duplicado)
    public UserEntity saveUser(UserEntity userEntity) {
        if (repository.existsByEmail(userEntity.getEmail())) {
            throw new IllegalArgumentException("Email already registered: " + userEntity.getEmail());
        }
        return repository.save(userEntity);
    }

    // Buscar usuário por e-mail
    public UserEntity findUserByEmail(String email) {
        return repository.findByEmail(email)
                .orElseThrow(() -> new EntityNotFoundException(
                        "User not found with email: " + email
                ));
    }

    // Listar todos os usuários
    public List<UserEntity> findAllUsers() {
        return repository.findAll();
    }

    public UserEntity updateUser(Long id, UserRequestDTO updatedUser) {
        UserEntity existingUser = repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("User not found with email: " + id));

        // Atualiza somente campos não nulos
        if (updatedUser.name() != null) {
            existingUser.setName(updatedUser.name());
        }

        if (updatedUser.email() != null &&
                !updatedUser.email().equals(existingUser.getEmail()) &&
                repository.existsByEmail(updatedUser.email())) {
            throw new IllegalArgumentException("Email already registered: " + updatedUser.email());
        }
        if (updatedUser.email() != null) {
            existingUser.setEmail(updatedUser.email());
        }

        return repository.save(existingUser);
    }

    // Deletar usuário por e-mail
    public void deleteUserByEmail(String email) {
        long deleted = repository.deleteByEmail(email);
        if (deleted == 0) {
            throw new EntityNotFoundException("No users found with email: " + email);
        }
    }
}
