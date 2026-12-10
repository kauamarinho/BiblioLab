package com.kauamarinho.restlab.controller;

import com.kauamarinho.restlab.dto.LivroAtualizacaoDTO;
import com.kauamarinho.restlab.dto.LivroListagemDTO;
import com.kauamarinho.restlab.dto.LivroRequestDTO;
import com.kauamarinho.restlab.dto.LivroResponseDTO;
import com.kauamarinho.restlab.service.LivroService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;

@RestController
@RequestMapping("/livros")
public class LivroController {

    private final LivroService service;

    public LivroController(LivroService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<LivroResponseDTO> criar(@RequestBody @Valid LivroRequestDTO request,
                                                  UriComponentsBuilder uriBuilder) {
        LivroResponseDTO criado = service.criar(request);
        URI uri = uriBuilder.path("/livros/{id}")
                .buildAndExpand(criado.id())
                .toUri();
        return ResponseEntity.created(uri).body(criado);
    }

    @GetMapping
    public ResponseEntity<Page<LivroListagemDTO>> listar(
            @PageableDefault(size = 10, sort = {"titulo"}) Pageable paginacao) {
        return ResponseEntity.ok(service.listar(paginacao));
    }

    @GetMapping("/{id}")
    public ResponseEntity<LivroResponseDTO> detalhar(@PathVariable Long id) {
        return ResponseEntity.ok(service.detalhar(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<LivroResponseDTO> atualizar(@PathVariable Long id,
                                                      @RequestBody @Valid LivroAtualizacaoDTO dados) {
        return ResponseEntity.ok(service.atualizar(id, dados));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        service.excluir(id);
        return ResponseEntity.noContent().build();
    }
}
