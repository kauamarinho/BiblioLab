package com.kauamarinho.restlab.service;

import com.kauamarinho.restlab.dto.LeitorRequestDTO;
import com.kauamarinho.restlab.dto.LeitorResponseDTO;
import com.kauamarinho.restlab.mapper.LeitorMapper;
import com.kauamarinho.restlab.model.Leitor;
import com.kauamarinho.restlab.repository.LeitorRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service // bean do Spring da camada de regra de negócio
public class LeitorService {

    private final LeitorRepository repository; // acesso ao banco
    private final LeitorMapper mapper;         // conversão DTO <-> entidade

    public LeitorService(LeitorRepository repository, LeitorMapper mapper) { // injeção pelo construtor
        this.repository = repository;
        this.mapper = mapper;
    }

    @Transactional // escrita no banco: se der erro no meio, rollback
    public LeitorResponseDTO cadastrar(LeitorRequestDTO request) {
        Leitor leitor = mapper.toEntity(request); // DTO -> entidade (com Endereco embutido)
        Leitor salvo = repository.save(leitor);   // INSERT INTO leitores (...)
        return mapper.toResponse(salvo);          // entidade -> DTO (já com o id gerado)
    }
}
