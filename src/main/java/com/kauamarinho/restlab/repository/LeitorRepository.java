package com.kauamarinho.restlab.repository;

import com.kauamarinho.restlab.model.Leitor;
import org.springframework.data.domain.Page;     // novo import
import org.springframework.data.domain.Pageable; // novo import
import org.springframework.data.jpa.repository.JpaRepository;

public interface LeitorRepository extends JpaRepository<Leitor, Long> {

    Page<Leitor> findAllByAtivoTrue(Pageable paginacao); // SELECT ... FROM leitores WHERE ativo = true LIMIT/OFFSET
}
