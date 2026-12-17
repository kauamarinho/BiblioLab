package com.kauamarinho.restlab.repository;

import com.kauamarinho.restlab.model.Emprestimo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmprestimoRepository extends JpaRepository<Emprestimo, Long> {
}
