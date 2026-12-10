package com.kauamarinho.restlab.service;

import com.kauamarinho.restlab.dto.LivroAtualizacaoDTO;
import com.kauamarinho.restlab.dto.LivroListagemDTO;
import com.kauamarinho.restlab.dto.LivroRequestDTO;
import com.kauamarinho.restlab.dto.LivroResponseDTO;
import com.kauamarinho.restlab.mapper.LivroMapper;
import com.kauamarinho.restlab.model.Livro;
import com.kauamarinho.restlab.repository.LivroRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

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
        return repository.findAllByAtivoTrue(paginacao)
                .map(LivroListagemDTO::new);
    }

    @Transactional(readOnly = true)
    public LivroResponseDTO detalhar(Long id) {
        Livro livro = repository.findById(id)
                .orElseThrow(EntityNotFoundException::new);
        return mapper.toResponse(livro);
    }

    /// @Transactional: o método roda dentro de uma transação. Se algo lançar exceção no meio,
    /// o Spring faz rollback e nada fica pela metade no banco.

    @Transactional
    public LivroResponseDTO criar(LivroRequestDTO request) {
        Livro livro = mapper.toEntity(request); // DTO -> entidade
        Livro salvo = repository.save(livro); // INSERT no H2
        return mapper.toResponse(salvo); // entidade -> DTO
    }

    @Transactional
    public LivroResponseDTO atualizar(Long id, LivroAtualizacaoDTO dados) {
        Livro livro = repository.getReferenceById(id);
        livro.atualizar(dados);
        return mapper.toResponse(livro);
    }

    @Transactional
    public void excluir(Long id) {
        Livro livro = repository.findById(id)
                .orElseThrow(EntityNotFoundException::new);
        livro.excluir();
    }
}
