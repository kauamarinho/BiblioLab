package com.kauamarinho.restlab.repository;

import com.kauamarinho.restlab.model.Livro;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;                                        // novo: "pode ter um livro, ou nenhum"

public interface LivroRepository extends JpaRepository<Livro, Long> {

    Page<Livro> findAllByAtivoTrue(Pageable paginacao);           // listagem (já existia)

    Optional<Livro> findByIdAndAtivoTrue(Long id);                // SELECT ... WHERE id = ? AND ativo = true
}
