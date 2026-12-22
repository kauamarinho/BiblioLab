package com.kauamarinho.restlab.controller;

import com.kauamarinho.restlab.dto.EmprestimoCancelamentoDTO;
import com.kauamarinho.restlab.dto.EmprestimoListagemDTO;
import com.kauamarinho.restlab.dto.EmprestimoRequestDTO;
import com.kauamarinho.restlab.dto.EmprestimoResponseDTO;
import com.kauamarinho.restlab.model.StatusEmprestimo;
import com.kauamarinho.restlab.service.EmprestimoService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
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

    @GetMapping
    public ResponseEntity<Page<EmprestimoListagemDTO>> listar(
            @RequestParam(required = false) StatusEmprestimo status,
            @PageableDefault(size = 10, sort = {"dataEmprestimo"},
                             direction = Sort.Direction.DESC) Pageable paginacao) {
        return ResponseEntity.ok(service.listar(status, paginacao));
    }

    @GetMapping("/{id}")
    public ResponseEntity<EmprestimoResponseDTO> detalhar(@PathVariable Long id) {
        return ResponseEntity.ok(service.detalhar(id));
    }

    @PatchMapping("/{id}/devolver")
    public ResponseEntity<EmprestimoResponseDTO> devolver(@PathVariable Long id) {
        return ResponseEntity.ok(service.devolver(id));
    }

    @PatchMapping("/{id}/renovar")
    public ResponseEntity<EmprestimoResponseDTO> renovar(@PathVariable Long id) {
        return ResponseEntity.ok(service.renovar(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> cancelar(@PathVariable Long id,
                                         @RequestBody @Valid EmprestimoCancelamentoDTO dados) {
        service.cancelar(id, dados);
        return ResponseEntity.noContent().build();
    }
}
