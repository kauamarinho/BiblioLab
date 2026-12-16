package com.kauamarinho.restlab.service;

import com.kauamarinho.restlab.dto.LeitorAtualizacaoDTO;
import com.kauamarinho.restlab.dto.LeitorListagemDTO;
import com.kauamarinho.restlab.dto.LeitorRequestDTO;
import com.kauamarinho.restlab.dto.LeitorResponseDTO;
import com.kauamarinho.restlab.exception.RecursoNaoEncontradoException;
import com.kauamarinho.restlab.model.Leitor;
import com.kauamarinho.restlab.repository.LeitorRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class LeitorService {

    private final LeitorRepository repository;

    public LeitorService(LeitorRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public LeitorResponseDTO cadastrar(LeitorRequestDTO request) {
        Leitor leitor = repository.save(new Leitor(request));
        return new LeitorResponseDTO(leitor);
    }

    @Transactional(readOnly = true)
    public Page<LeitorListagemDTO> listar(Pageable paginacao) {
        return repository.findAllByAtivoTrue(paginacao)
                .map(LeitorListagemDTO::new);
    }

    @Transactional(readOnly = true)
    public LeitorResponseDTO detalhar(Long id) {
        return new LeitorResponseDTO(buscarAtivo(id));
    }

    @Transactional
    public LeitorResponseDTO atualizar(Long id, LeitorAtualizacaoDTO dados) {
        Leitor leitor = buscarAtivo(id);
        leitor.atualizar(dados);
        return new LeitorResponseDTO(leitor);
    }

    @Transactional
    public void excluir(Long id) {
        Leitor leitor = buscarAtivo(id);
        leitor.excluir();
    }

    private Leitor buscarAtivo(Long id) {
        return repository.findByIdAndAtivoTrue(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Leitor não encontrado: " + id));
    }
}
