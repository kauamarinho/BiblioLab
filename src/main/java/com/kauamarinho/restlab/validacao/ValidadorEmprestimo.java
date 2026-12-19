package com.kauamarinho.restlab.validacao;

import com.kauamarinho.restlab.dto.EmprestimoRequestDTO;

public interface ValidadorEmprestimo {

    void validar(EmprestimoRequestDTO dados);
}
