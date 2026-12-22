package com.kauamarinho.restlab.dto;

import com.kauamarinho.restlab.model.MotivoCancelamento;
import jakarta.validation.constraints.NotNull;

public record EmprestimoCancelamentoDTO(

        @NotNull(message = "O motivo do cancelamento é obrigatório")
        MotivoCancelamento motivo) {
}
