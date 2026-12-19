package com.kauamarinho.restlab.controller;

import com.kauamarinho.restlab.dto.EmprestimoListagemDTO;
import com.kauamarinho.restlab.dto.LeitorAtualizacaoDTO;
import com.kauamarinho.restlab.dto.LeitorListagemDTO;
import com.kauamarinho.restlab.dto.LeitorRequestDTO;
import com.kauamarinho.restlab.dto.LeitorResponseDTO;
import com.kauamarinho.restlab.service.EmprestimoService;
import com.kauamarinho.restlab.service.LeitorService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;

@RestController             // controller REST: o retorno vira JSON
@RequestMapping("/leitores") // todas as rotas desta classe começam com /leitores
public class LeitorController {

    private final LeitorService service;

    private final EmprestimoService emprestimoService;

    public LeitorController(LeitorService service, EmprestimoService emprestimoService) {
        this.service = service;
        this.emprestimoService = emprestimoService;
    }

    @PostMapping // POST /leitores
    public ResponseEntity<LeitorResponseDTO> cadastrar(@RequestBody @Valid LeitorRequestDTO request, // JSON -> DTO + validação
                                                       UriComponentsBuilder uriBuilder) {           // ajuda a montar a URL do recurso criado
        LeitorResponseDTO criado = service.cadastrar(request);
        URI uri = uriBuilder.path("/leitores/{id}")
                .buildAndExpand(criado.id())
                .toUri();
        return ResponseEntity.created(uri).body(criado); // 201 + Location + corpo
    }

    @GetMapping // GET /leitores
    public ResponseEntity<Page<LeitorListagemDTO>> listar(
            @PageableDefault(size = 10, sort = {"nome"}) Pageable paginacao) { // padrão: 10 por página, ordem alfabética
        return ResponseEntity.ok(service.listar(paginacao));                   // 200 + página em JSON
    }

    @GetMapping("/{id}")
    public ResponseEntity<LeitorResponseDTO> detalhar(@PathVariable Long id) {
        return ResponseEntity.ok(service.detalhar(id));
    }

    @GetMapping("/{id}/emprestimos")
    public ResponseEntity<Page<EmprestimoListagemDTO>> listarEmprestimos(
            @PathVariable Long id,
            @PageableDefault(size = 10, sort = {"dataEmprestimo"},
                             direction = Sort.Direction.DESC) Pageable paginacao) {
        return ResponseEntity.ok(emprestimoService.listarPorLeitor(id, paginacao));
    }

    @PutMapping("/{id}")
    public ResponseEntity<LeitorResponseDTO> atualizar(@PathVariable Long id,
                                                       @RequestBody @Valid LeitorAtualizacaoDTO dados) {
        return ResponseEntity.ok(service.atualizar(id, dados));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        service.excluir(id);
        return ResponseEntity.noContent().build();
    }
}
