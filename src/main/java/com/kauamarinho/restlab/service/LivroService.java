package com.kauamarinho.restlab.service;

import com.kauamarinho.restlab.dto.LivroListagemDTO;
import com.kauamarinho.restlab.dto.LivroRequestDTO;
import com.kauamarinho.restlab.dto.LivroResponseDTO;
import com.kauamarinho.restlab.mapper.LivroMapper;
import com.kauamarinho.restlab.model.Livro;
import com.kauamarinho.restlab.repository.LivroRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional; // use este import, não o jakarta.transaction.Transactional

@Service
public class LivroService {

    private final LivroRepository repository;  // Os campos final garantem que nada fica nulo e facilitam testar com Mockito.
    private final LivroMapper mapper;

    public LivroService(LivroRepository repository, LivroMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Transactional(readOnly = true)
    public Page<LivroListagemDTO> listar(Pageable paginacao) {
        return repository.findAll(paginacao).map(LivroListagemDTO::new);
    }

    /// @Transactional: o método roda dentro de uma transação. Se algo lançar exceção no meio,
    /// o Spring faz rollback e nada fica pela metade no banco.
    /// Por enquanto só o criar escreve. Quando entrarem atualizar e excluir, eles também recebem @Transactional.
    /// Métodos só de leitura (listar, buscar) vão usar @Transactional(readOnly = true) mais para frente.
    @Transactional
    public LivroResponseDTO criar(LivroRequestDTO request) {
        Livro livro = mapper.toEntity(request); // DTO -> entidade
        Livro salvo = repository.save(livro); // INSERT no H2
        return mapper.toResponse(salvo); // entidade -> DTO
    }
}
