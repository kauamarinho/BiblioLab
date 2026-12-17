CREATE TABLE emprestimos (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    livro_id BIGINT NOT NULL,
    leitor_id BIGINT NOT NULL,
    data_emprestimo TIMESTAMP NOT NULL,
    data_devolucao_prevista DATE NOT NULL,
    data_devolucao TIMESTAMP,
    status VARCHAR(20) NOT NULL,

    CONSTRAINT fk_emprestimos_livro_id FOREIGN KEY (livro_id) REFERENCES livros(id),
    CONSTRAINT fk_emprestimos_leitor_id FOREIGN KEY (leitor_id) REFERENCES leitores(id)
);
