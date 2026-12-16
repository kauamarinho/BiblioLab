package com.kauamarinho.restlab.service;

import com.kauamarinho.restlab.dto.LivroAtualizacaoDTO;
import com.kauamarinho.restlab.dto.LivroListagemDTO;
import com.kauamarinho.restlab.dto.LivroRequestDTO;
import com.kauamarinho.restlab.dto.LivroResponseDTO;
import com.kauamarinho.restlab.exception.RecursoNaoEncontradoException;
import com.kauamarinho.restlab.model.Livro;
import com.kauamarinho.restlab.repository.LivroRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class LivroService {

    private final LivroRepository repository;

    public LivroService(LivroRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public LivroResponseDTO criar(LivroRequestDTO request) {
        Livro livro = repository.save(new Livro(request));
        return new LivroResponseDTO(livro);
    }

    @Transactional(readOnly = true)
    public Page<LivroListagemDTO> listar(Pageable paginacao) {
        return repository.findAllByAtivoTrue(paginacao)
                .map(LivroListagemDTO::new);
    }

    @Transactional(readOnly = true)
    public LivroResponseDTO detalhar(Long id) {
        return new LivroResponseDTO(buscarAtivo(id));
    }

    @Transactional
    public LivroResponseDTO atualizar(Long id, LivroAtualizacaoDTO dados) {
        Livro livro = buscarAtivo(id);
        livro.atualizar(dados);
        return new LivroResponseDTO(livro);
    }

    @Transactional
    public void excluir(Long id) {
        buscarAtivo(id).excluir();
    }

    private Livro buscarAtivo(Long id) {
        return repository.findByIdAndAtivoTrue(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Livro não encontrado: " + id));
    }
}
