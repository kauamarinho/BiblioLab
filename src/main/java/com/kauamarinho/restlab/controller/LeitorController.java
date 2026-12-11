package com.kauamarinho.restlab.controller;

import com.kauamarinho.restlab.dto.LeitorListagemDTO;        // novo import
import com.kauamarinho.restlab.dto.LeitorRequestDTO;
import com.kauamarinho.restlab.dto.LeitorResponseDTO;
import com.kauamarinho.restlab.service.LeitorService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;                 // novo import
import org.springframework.data.domain.Pageable;             // novo import
import org.springframework.data.web.PageableDefault;         // novo import
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;

@RestController             // controller REST: o retorno vira JSON
@RequestMapping("/leitores") // todas as rotas desta classe começam com /leitores
public class LeitorController {

    private final LeitorService service;

    public LeitorController(LeitorService service) {
        this.service = service;
    }

    @PostMapping // POST /leitores
    public ResponseEntity<LeitorResponseDTO> cadastrar(@RequestBody @Valid LeitorRequestDTO request, // JSON -> DTO + validação
                                                       UriComponentsBuilder uriBuilder) {           // ajuda a montar a URL do recurso criado
        LeitorResponseDTO criado = service.cadastrar(request);
        URI uri = uriBuilder.path("/leitores/{id}")  // ex.: http://localhost:8080/leitores/1
                .buildAndExpand(criado.id())        // troca {id} pelo id gerado
                .toUri();
        return ResponseEntity.created(uri).body(criado); // 201 + Location + corpo
    }

    @GetMapping // GET /leitores
    public ResponseEntity<Page<LeitorListagemDTO>> listar(
            @PageableDefault(size = 10, sort = {"nome"}) Pageable paginacao) { // padrão: 10 por página, ordem alfabética
        return ResponseEntity.ok(service.listar(paginacao));                   // 200 + página em JSON
    }
}
