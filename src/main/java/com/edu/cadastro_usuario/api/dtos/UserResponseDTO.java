package com.edu.cadastro_usuario.api.dtos;

public record UserResponseDTO(
        Long id,
        String nome,
        String email,
        String telefone
) {
}
