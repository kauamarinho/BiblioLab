package com.kauamarinho.restlab.validacao;

import com.kauamarinho.restlab.dto.EmprestimoRequestDTO;
import com.kauamarinho.restlab.exception.RegraDeNegocioException;
import com.kauamarinho.restlab.model.StatusEmprestimo;
import com.kauamarinho.restlab.repository.EmprestimoRepository;
import org.springframework.stereotype.Component;

@Component
public class ValidadorLivroDisponivel implements ValidadorEmprestimo {

    private final EmprestimoRepository repository;

    public ValidadorLivroDisponivel(EmprestimoRepository repository) {
        this.repository = repository;
    }

    @Override
    public void validar(EmprestimoRequestDTO dados) {
        if (repository.existsByLivroIdAndStatus(dados.idLivro(), StatusEmprestimo.ATIVO)) {
            throw new RegraDeNegocioException("Livro já está emprestado: " + dados.idLivro());
        }
    }
}
