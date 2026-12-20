package com.kauamarinho.restlab.validacao;

import com.kauamarinho.restlab.dto.EmprestimoRequestDTO;
import com.kauamarinho.restlab.exception.RegraDeNegocioException;
import org.springframework.stereotype.Component;

import java.time.DayOfWeek;
import java.time.LocalDateTime;

@Component
public class ValidadorHorarioFuncionamento implements ValidadorEmprestimo {

    private static final int HORA_ABERTURA = 8;
    private static final int HORA_FECHAMENTO = 20;

    @Override
    public void validar(EmprestimoRequestDTO dados) {
        LocalDateTime agora = LocalDateTime.now();
        boolean domingo = agora.getDayOfWeek() == DayOfWeek.SUNDAY;
        boolean antesDaAbertura = agora.getHour() < HORA_ABERTURA;
        boolean depoisDoFechamento = agora.getHour() >= HORA_FECHAMENTO;
        if (domingo || antesDaAbertura || depoisDoFechamento) {
            throw new RegraDeNegocioException("Empréstimos só podem ser feitos de segunda a sábado, das "
                    + HORA_ABERTURA + "h às " + HORA_FECHAMENTO + "h");
        }
    }
}
