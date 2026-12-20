package com.kauamarinho.restlab.validacao;

import com.kauamarinho.restlab.dto.EmprestimoRequestDTO;
import com.kauamarinho.restlab.exception.RegraDeNegocioException;
import com.kauamarinho.restlab.model.StatusEmprestimo;
import com.kauamarinho.restlab.repository.EmprestimoRepository;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class ValidadorLeitorSemAtraso implements ValidadorEmprestimo {

    private final EmprestimoRepository repository;

    public ValidadorLeitorSemAtraso(EmprestimoRepository repository) {
        this.repository = repository;
    }

    @Override
    public void validar(EmprestimoRequestDTO dados) {
        boolean temAtraso = repository.existsByLeitorIdAndStatusAndDataDevolucaoPrevistaBefore(
                dados.idLeitor(), StatusEmprestimo.ATIVO, LocalDate.now());
        if (temAtraso) {
            throw new RegraDeNegocioException("O leitor possui empréstimo em atraso e não pode pegar novos livros: "
                    + dados.idLeitor());
        }
    }
}
