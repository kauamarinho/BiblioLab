package com.kauamarinho.restlab.controller;

import com.kauamarinho.restlab.model.Livro;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.kauamarinho.restlab.repository.LivroRepository;

import java.util.List;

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

    public LivroController(LivroRepository repository){
        this.repository = repository;
    }

    @GetMapping
    public List<Livro> findAll(){
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Livro> buscar(@PathVariable Long id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Livro salvar(@RequestBody Livro livro){
        return repository.save(livro);
    }
    // PUT /livros/{id}: substitui os dados de um livro que já existe
    @PutMapping("/{id}")
    public ResponseEntity<Livro> atualizar(@PathVariable Long id, @RequestBody Livro dados) {
        // findById devolve um Optional: o livro pode não existir

        return repository.findById(id).map(livro -> {

            // copia os dados novos (vindos do JSON) para o livro que já está no banco
            livro.setTitulo(dados.getTitulo());
            livro.setAutor(dados.getAutor());
            livro.setIsbn(dados.getIsbn());
            livro.setAnoPublicacao(dados.getAnoPublicacao());

            // como o livro já tem id, o save faz UPDATE em vez de INSERT
            return ResponseEntity.ok(repository.save(livro));

            // se o id não existir, responde 404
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
