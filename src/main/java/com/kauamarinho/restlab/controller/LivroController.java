package com.kauamarinho.restlab.controller;

import com.kauamarinho.restlab.dto.LivroListagemDTO;
import com.kauamarinho.restlab.dto.LivroRequestDTO;
import com.kauamarinho.restlab.dto.LivroResponseDTO;
import com.kauamarinho.restlab.model.Livro;
import com.kauamarinho.restlab.service.LivroService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.kauamarinho.restlab.repository.LivroRepository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;

// @GetMapping, @PostMapping, @PutMapping e @DeleteMapping

// ligam um método HTTP a um método Java. GET lê, POST cria, PUT substitui e DELETE apaga.

//@PathVariable lê o {id} da URL.
// @RequestBody converte o JSON do corpo em objeto Java.

//O repository é injetado pelo construtor.
// Isso é injeção de dependência:
// o Spring cria o LivroRepository e entrega pronto.
// Com um único construtor, nem precisa de @Autowired.

@RestController // @RestController junta @Controller e @ResponseBody: a classe recebe requisições HTTP e o retorno vira JSON automaticamente.
@RequestMapping("/livros") // @RequestMapping("/livros") define o prefixo de URL de todos os métodos.

public class LivroController {

    private final LivroRepository repository;
    private final LivroService service;

    public LivroController(LivroRepository repository, LivroService service){
        this.repository = repository;
        this.service = service;
    }

    @GetMapping("/{id}")
    public ResponseEntity<Livro> buscar(@PathVariable Long id) {
            return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping
    public Page<LivroListagemDTO> listar(@PageableDefault(size = 10, sort = {"titulo"}) Pageable paginacao) {
        return service.listar(paginacao);
    }




    /// @Valid dispara as validações do DTO (@NotBlank, @Size, @NotNull) antes de entrar no método.
    ///Se algo falhar, o Spring responde 400 Bad Request sem chegar no service.

    @PostMapping
    public ResponseEntity<LivroResponseDTO> criar(@RequestBody @Valid LivroRequestDTO request) {
        LivroResponseDTO criado = service.criar(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(criado);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Livro> atualizar(@PathVariable Long id, @RequestBody Livro dados) {

        return repository.findById(id).map(livro -> {
            livro.setTitulo(dados.getTitulo());
            livro.setAutor(dados.getAutor());
            livro.setIsbn(dados.getIsbn());
            livro.setAnoPublicacao(dados.getAnoPublicacao());
            return ResponseEntity.ok(repository.save(livro));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        if (!repository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        repository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
