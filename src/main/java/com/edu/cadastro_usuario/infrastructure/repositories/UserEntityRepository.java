package com.edu.cadastro_usuario.infrastructure.repositories;

import com.edu.cadastro_usuario.domain.entities.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserEntityRepository extends JpaRepository<UserEntity, Long> {
    Optional<UserEntity> findByEmail(String email);
    boolean existsByEmail(String email);
    long deleteByEmail(String email);

}
