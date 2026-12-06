package com.kauamarinho.restlab.mapper;

import com.kauamarinho.restlab.dto.LivroRequestDTO;
import com.kauamarinho.restlab.dto.LivroResponseDTO;
import com.kauamarinho.restlab.model.Livro;
import org.springframework.stereotype.Component;

/// O mapper é a classe que converte um objeto em outro: DTO para entidade e entidade para DTO.
/// Ele existe para esse código de conversão não ficar espalhado pelo service e pelo controller.
/// Por que precisamos converter: a API trabalha com DTOs (o que entra e sai em JSON),
///  e o banco trabalha com entidades. Alguém tem que fazer a ponte entre os dois.



@Component
public class LivroMapper {

    /// DTO que chegou na API -> entidade que vai para o banco
    public Livro toEntity(LivroRequestDTO dto) {
        Livro livro = new Livro();
        livro.setTitulo(dto.titulo());
        livro.setAutor(dto.autor());
        livro.setIsbn(dto.isbn());
        livro.setAnoPublicacao(dto.anoPublicacao());
        livro.setGenero(dto.genero());
        return livro;
    }

    /// entidade que veio do banco -> DTO que sai na resposta
    public LivroResponseDTO toResponse(Livro livro) {
        return new LivroResponseDTO(
                livro.getId(),
                livro.getTitulo(),
                livro.getAutor(),
                livro.getIsbn(),
                livro.getAnoPublicacao(),
                livro.getGenero());
    }
}