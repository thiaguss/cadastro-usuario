package com.edu.cadastro_usuario.api.exceptions;

import java.time.LocalDateTime;

public record ErrorResponse(
        String message,
        String path,
        int status,
        LocalDateTime timestamp
) {
}
