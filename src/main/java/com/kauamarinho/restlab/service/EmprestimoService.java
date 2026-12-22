package com.kauamarinho.restlab.service;

import com.kauamarinho.restlab.dto.EmprestimoCancelamentoDTO;
import com.kauamarinho.restlab.dto.EmprestimoListagemDTO;
import com.kauamarinho.restlab.dto.EmprestimoRequestDTO;
import com.kauamarinho.restlab.dto.EmprestimoResponseDTO;
import com.kauamarinho.restlab.exception.RecursoNaoEncontradoException;
import com.kauamarinho.restlab.exception.RegraDeNegocioException;
import com.kauamarinho.restlab.model.Emprestimo;
import com.kauamarinho.restlab.model.Leitor;
import com.kauamarinho.restlab.model.Livro;
import com.kauamarinho.restlab.model.StatusEmprestimo;
import com.kauamarinho.restlab.repository.EmprestimoRepository;
import com.kauamarinho.restlab.repository.LeitorRepository;
import com.kauamarinho.restlab.repository.LivroRepository;
import com.kauamarinho.restlab.validacao.ValidadorEmprestimo;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class EmprestimoService {

    private static final int MAXIMO_RENOVACOES = 2;
    private static final int DIAS_RENOVACAO = 7;
    private static final int HORAS_PARA_CANCELAR = 24;

    private final EmprestimoRepository repository;
    private final LivroRepository livroRepository;
    private final LeitorRepository leitorRepository;
    private final List<ValidadorEmprestimo> validadores;

    public EmprestimoService(EmprestimoRepository repository,
                             LivroRepository livroRepository,
                             LeitorRepository leitorRepository,
                             List<ValidadorEmprestimo> validadores) {
        this.repository = repository;
        this.livroRepository = livroRepository;
        this.leitorRepository = leitorRepository;
        this.validadores = validadores;
    }

    @Transactional
    public EmprestimoResponseDTO emprestar(EmprestimoRequestDTO dados) {
        Livro livro = livroRepository.findByIdAndAtivoTrue(dados.idLivro())
                .orElseThrow(() -> new RegraDeNegocioException("Livro informado não existe ou está inativo: " + dados.idLivro()));
        Leitor leitor = leitorRepository.findByIdAndAtivoTrue(dados.idLeitor())
                .orElseThrow(() -> new RegraDeNegocioException("Leitor informado não existe ou está inativo: " + dados.idLeitor()));

        validadores.forEach(validador -> validador.validar(dados));

        Emprestimo emprestimo = repository.save(new Emprestimo(livro, leitor, dados.dataDevolucaoPrevista()));
        return new EmprestimoResponseDTO(emprestimo);
    }

    @Transactional(readOnly = true)
    public EmprestimoResponseDTO detalhar(Long id) {
        Emprestimo emprestimo = repository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Empréstimo não encontrado: " + id));
        return new EmprestimoResponseDTO(emprestimo);
    }

    @Transactional(readOnly = true)
    public Page<EmprestimoListagemDTO> listar(StatusEmprestimo status, Pageable paginacao) {
        return repository.listarPorStatus(status, paginacao)
                .map(EmprestimoListagemDTO::new);
    }

    @Transactional(readOnly = true)
    public Page<EmprestimoListagemDTO> listarPorLeitor(Long idLeitor, Pageable paginacao) {
        if (!leitorRepository.existsById(idLeitor)) {
            throw new RecursoNaoEncontradoException("Leitor não encontrado: " + idLeitor);
        }
        return repository.findAllByLeitorId(idLeitor, paginacao)
                .map(EmprestimoListagemDTO::new);
    }

    @Transactional
    public EmprestimoResponseDTO devolver(Long id) {
        Emprestimo emprestimo = buscarAtivo(id, "devolver");
        emprestimo.devolver();
        return new EmprestimoResponseDTO(emprestimo);
    }

    @Transactional
    public EmprestimoResponseDTO renovar(Long id) {
        Emprestimo emprestimo = buscarAtivo(id, "renovar");
        if (emprestimo.getDataDevolucaoPrevista().isBefore(LocalDate.now())) {
            throw new RegraDeNegocioException("Não é possível renovar um empréstimo em atraso. A devolução era até "
                    + emprestimo.getDataDevolucaoPrevista());
        }
        if (emprestimo.getRenovacoes() >= MAXIMO_RENOVACOES) {
            throw new RegraDeNegocioException("O empréstimo já atingiu o limite de " + MAXIMO_RENOVACOES
                    + " renovações: " + id);
        }
        emprestimo.renovar(DIAS_RENOVACAO);
        return new EmprestimoResponseDTO(emprestimo);
    }

    @Transactional
    public void cancelar(Long id, EmprestimoCancelamentoDTO dados) {
        Emprestimo emprestimo = buscarAtivo(id, "cancelar");
        LocalDateTime limite = emprestimo.getDataEmprestimo().plusHours(HORAS_PARA_CANCELAR);
        if (LocalDateTime.now().isAfter(limite)) {
            throw new RegraDeNegocioException("Só é possível cancelar até " + HORAS_PARA_CANCELAR
                    + " horas depois do empréstimo");
        }
        emprestimo.cancelar(dados.motivo());
    }

    private Emprestimo buscarAtivo(Long id, String acao) {
        Emprestimo emprestimo = repository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Empréstimo não encontrado: " + id));
        if (emprestimo.getStatus() != StatusEmprestimo.ATIVO) {
            throw new RegraDeNegocioException("Só é possível " + acao + " um empréstimo ativo. Status atual: "
                    + emprestimo.getStatus());
        }
        return emprestimo;
    }
}
