package com.kauamarinho.restlab.controller;

import com.kauamarinho.restlab.dto.EmprestimoRequestDTO;
import com.kauamarinho.restlab.dto.EmprestimoResponseDTO;
import com.kauamarinho.restlab.service.EmprestimoService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;

@RestController
@RequestMapping("/emprestimos")
public class EmprestimoController {

    private final EmprestimoService service;

    public EmprestimoController(EmprestimoService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<EmprestimoResponseDTO> emprestar(@RequestBody @Valid EmprestimoRequestDTO dados,
                                                           UriComponentsBuilder uriBuilder) {
        EmprestimoResponseDTO criado = service.emprestar(dados);
        URI uri = uriBuilder.path("/emprestimos/{id}")
                .buildAndExpand(criado.id())
                .toUri();
        return ResponseEntity.created(uri).body(criado);
    }

    @GetMapping("/{id}")
    public ResponseEntity<EmprestimoResponseDTO> detalhar(@PathVariable Long id) {
        return ResponseEntity.ok(service.detalhar(id));
    }
}
