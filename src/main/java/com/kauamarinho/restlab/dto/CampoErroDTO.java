package com.kauamarinho.restlab.dto;

import org.springframework.validation.FieldError;

public record CampoErroDTO(String campo, String mensagem) {

    public CampoErroDTO(FieldError erro) {
        this(erro.getField(), erro.getDefaultMessage());
    }
}
