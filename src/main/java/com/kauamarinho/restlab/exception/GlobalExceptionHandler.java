package com.kauamarinho.restlab.exception;

import com.kauamarinho.restlab.dto.CampoErroDTO;
import com.kauamarinho.restlab.dto.ErroResponseDTO;
import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.HttpMediaTypeNotSupportedException;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.servlet.resource.NoResourceFoundException;

import java.util.List;

@RestControllerAdvice
public class GlobalExceptionHandler {

    private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler(RecursoNaoEncontradoException.class)
    public ResponseEntity<ErroResponseDTO> tratarNaoEncontrado(RecursoNaoEncontradoException ex,
                                                               HttpServletRequest request) {
        HttpStatus status = HttpStatus.NOT_FOUND;
        ErroResponseDTO corpo = new ErroResponseDTO(status, ex.getMessage(), request.getRequestURI());
        return ResponseEntity.status(status).body(corpo);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErroResponseDTO> tratarValidacao(MethodArgumentNotValidException ex,
                                                           HttpServletRequest request) {
        List<CampoErroDTO> campos = ex.getFieldErrors().stream()
                .map(CampoErroDTO::new)
                .toList();
        HttpStatus status = HttpStatus.BAD_REQUEST;
        ErroResponseDTO corpo = new ErroResponseDTO(status, "Dados inválidos", request.getRequestURI(), campos);
        return ResponseEntity.status(status).body(corpo);
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<ErroResponseDTO> tratarConflito(DataIntegrityViolationException ex,
                                                          HttpServletRequest request) {
        HttpStatus status = HttpStatus.CONFLICT;
        String mensagem = "Os dados conflitam com um registro já existente (ex.: e-mail ou CPF já cadastrado)";
        ErroResponseDTO corpo = new ErroResponseDTO(status, mensagem, request.getRequestURI());
        return ResponseEntity.status(status).body(corpo);
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ErroResponseDTO> tratarCorpoInvalido(HttpMessageNotReadableException ex,
                                                               HttpServletRequest request) {
        HttpStatus status = HttpStatus.BAD_REQUEST;
        String mensagem = "Corpo da requisição inválido: confira o formato do JSON e os valores dos campos";
        ErroResponseDTO corpo = new ErroResponseDTO(status, mensagem, request.getRequestURI());
        return ResponseEntity.status(status).body(corpo);
    }

    @ExceptionHandler(RegraDeNegocioException.class)
    public ResponseEntity<ErroResponseDTO> tratarRegraDeNegocio(RegraDeNegocioException ex,
                                                                HttpServletRequest request) {
        HttpStatus status = HttpStatus.BAD_REQUEST;
        ErroResponseDTO corpo = new ErroResponseDTO(status, ex.getMessage(), request.getRequestURI());
        return ResponseEntity.status(status).body(corpo);
    }

    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<ErroResponseDTO> tratarTipoInvalido(MethodArgumentTypeMismatchException ex,
                                                              HttpServletRequest request) {
        HttpStatus status = HttpStatus.BAD_REQUEST;
        String mensagem = "Valor inválido para o parâmetro '" + ex.getName() + "': " + ex.getValue();
        ErroResponseDTO corpo = new ErroResponseDTO(status, mensagem, request.getRequestURI());
        return ResponseEntity.status(status).body(corpo);
    }

    @ExceptionHandler(NoResourceFoundException.class)
    public ResponseEntity<ErroResponseDTO> tratarRotaInexistente(NoResourceFoundException ex,
                                                                 HttpServletRequest request) {
        HttpStatus status = HttpStatus.NOT_FOUND;
        ErroResponseDTO corpo = new ErroResponseDTO(status, "Rota não encontrada", request.getRequestURI());
        return ResponseEntity.status(status).body(corpo);
    }

    @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
    public ResponseEntity<ErroResponseDTO> tratarMetodoNaoSuportado(HttpRequestMethodNotSupportedException ex,
                                                                    HttpServletRequest request) {
        HttpStatus status = HttpStatus.METHOD_NOT_ALLOWED;
        String mensagem = "Método " + ex.getMethod() + " não é suportado nesta rota";
        ErroResponseDTO corpo = new ErroResponseDTO(status, mensagem, request.getRequestURI());
        return ResponseEntity.status(status).body(corpo);
    }

    @ExceptionHandler(HttpMediaTypeNotSupportedException.class)
    public ResponseEntity<ErroResponseDTO> tratarTipoDeConteudo(HttpMediaTypeNotSupportedException ex,
                                                                HttpServletRequest request) {
        HttpStatus status = HttpStatus.UNSUPPORTED_MEDIA_TYPE;
        String mensagem = "Tipo de conteúdo não suportado: envie o corpo como application/json";
        ErroResponseDTO corpo = new ErroResponseDTO(status, mensagem, request.getRequestURI());
        return ResponseEntity.status(status).body(corpo);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErroResponseDTO> tratarErroInesperado(Exception ex,
                                                                HttpServletRequest request) {
        log.error("Erro inesperado em {} {}", request.getMethod(), request.getRequestURI(), ex);
        HttpStatus status = HttpStatus.INTERNAL_SERVER_ERROR;
        String mensagem = "Erro interno no servidor. Tente novamente mais tarde";
        ErroResponseDTO corpo = new ErroResponseDTO(status, mensagem, request.getRequestURI());
        return ResponseEntity.status(status).body(corpo);
    }
}
