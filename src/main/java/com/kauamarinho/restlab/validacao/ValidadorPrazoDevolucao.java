package com.kauamarinho.restlab.validacao;

import com.kauamarinho.restlab.dto.EmprestimoRequestDTO;
import com.kauamarinho.restlab.exception.RegraDeNegocioException;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class ValidadorPrazoDevolucao implements ValidadorEmprestimo {

    private static final int PRAZO_MAXIMO_DIAS = 14;

    @Override
    public void validar(EmprestimoRequestDTO dados) {
        LocalDate dataLimite = LocalDate.now().plusDays(PRAZO_MAXIMO_DIAS);
        if (dados.dataDevolucaoPrevista().isAfter(dataLimite)) {
            throw new RegraDeNegocioException("O prazo máximo de empréstimo é de " + PRAZO_MAXIMO_DIAS
                    + " dias: a devolução deve ser até " + dataLimite);
        }
    }
}
