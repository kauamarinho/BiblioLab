package com.kauamarinho.restlab.repository;

import com.kauamarinho.restlab.model.Livro;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LivroRepository extends JpaRepository<Livro, Long> {

    Page<Livro> findAllByAtivoTrue(Pageable paginacao);
}
