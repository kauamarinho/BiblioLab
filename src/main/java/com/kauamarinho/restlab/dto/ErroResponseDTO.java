package com.kauamarinho.restlab.dto;

import org.springframework.http.HttpStatus;

import java.time.LocalDateTime;
import java.util.List;

public record ErroResponseDTO(
        LocalDateTime timestamp,
        int status,
        String erro,
        String mensagem,
        String caminho,
        List<CampoErroDTO> campos) {

    public ErroResponseDTO(HttpStatus status, String mensagem, String caminho, List<CampoErroDTO> campos) {
        this(LocalDateTime.now(), status.value(), status.getReasonPhrase(), mensagem, caminho, campos);
    }

    public ErroResponseDTO(HttpStatus status, String mensagem, String caminho) {
        this(status, mensagem, caminho, List.of());
    }
}
