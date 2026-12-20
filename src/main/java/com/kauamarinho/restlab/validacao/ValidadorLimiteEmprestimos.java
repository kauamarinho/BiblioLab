package com.kauamarinho.restlab.validacao;

import com.kauamarinho.restlab.dto.EmprestimoRequestDTO;
import com.kauamarinho.restlab.exception.RegraDeNegocioException;
import com.kauamarinho.restlab.model.StatusEmprestimo;
import com.kauamarinho.restlab.repository.EmprestimoRepository;
import org.springframework.stereotype.Component;

@Component
public class ValidadorLimiteEmprestimos implements ValidadorEmprestimo {

    private static final int LIMITE_EMPRESTIMOS_ATIVOS = 3;

    private final EmprestimoRepository repository;

    public ValidadorLimiteEmprestimos(EmprestimoRepository repository) {
        this.repository = repository;
    }

    @Override
    public void validar(EmprestimoRequestDTO dados) {
        long ativos = repository.countByLeitorIdAndStatus(dados.idLeitor(), StatusEmprestimo.ATIVO);
        if (ativos >= LIMITE_EMPRESTIMOS_ATIVOS) {
            throw new RegraDeNegocioException("O leitor já atingiu o limite de " + LIMITE_EMPRESTIMOS_ATIVOS
                    + " empréstimos ativos: " + dados.idLeitor());
        }
    }
}
