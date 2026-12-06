package com.kauamarinho.restlab.service;

import com.kauamarinho.restlab.dto.LivroRequestDTO;
import com.kauamarinho.restlab.dto.LivroResponseDTO;
import com.kauamarinho.restlab.mapper.LivroMapper;
import com.kauamarinho.restlab.model.Livro;
import com.kauamarinho.restlab.repository.LivroRepository;
import org.springframework.stereotype.Service;

@Service
public class LivroService {

    private final LivroRepository repository;
    private final LivroMapper mapper;

    public LivroService(LivroRepository repository, LivroMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    public LivroResponseDTO criar(LivroRequestDTO request) {
        Livro livro = mapper.toEntity(request);
        Livro salvo = repository.save(livro);
        return mapper.toResponse(salvo);
    }
}
