package com.kauamarinho.restlab.repository;

import com.kauamarinho.restlab.model.Leitor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface LeitorRepository extends JpaRepository<Leitor, Long> {

    Page<Leitor> findAllByAtivoTrue(Pageable paginacao);

    Optional<Leitor> findByIdAndAtivoTrue(Long id);
}
