package com.kauamarinho.restlab.dto;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record EmprestimoRequestDTO(

        @NotNull(message = "O id do livro é obrigatório")
        Long idLivro,

        @NotNull(message = "O id do leitor é obrigatório")
        Long idLeitor,

        @NotNull(message = "A data de devolução prevista é obrigatória")
        @Future(message = "A data de devolução prevista deve ser uma data futura")
        LocalDate dataDevolucaoPrevista) {
}
