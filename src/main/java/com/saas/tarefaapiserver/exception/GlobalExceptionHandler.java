package com.saas.tarefaapiserver.exception;

import com.saas.tarefaapiserver.contato.ContatoNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.stream.Collectors;

/**
 * Intercepta exceções lançadas pelos controllers e retorna
 * respostas HTTP padronizadas com mensagens de erro claras.
 *
 * @RestControllerAdvice = captura exceções de TODOS os controllers.
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    // Record que representa o corpo padrão de erro da API
    public record ErrorResponse(int status, String mensagem, LocalDateTime timestamp) {}

    /**
     * Trata contato não encontrado → HTTP 404
     */
    @ExceptionHandler(ContatoNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleContatoNotFound(ContatoNotFoundException ex) {
        ErrorResponse erro = new ErrorResponse(
                HttpStatus.NOT_FOUND.value(),
                ex.getMessage(),
                LocalDateTime.now()
        );
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(erro);
    }

    /**
     * Trata erros de validação (@Valid) → HTTP 400
     * Mostra quais campos falharam e por quê.
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleValidation(MethodArgumentNotValidException ex) {
        String mensagem = ex.getBindingResult().getFieldErrors().stream()
                .map(f -> f.getField() + ": " + f.getDefaultMessage())
                .collect(Collectors.joining(", "));

        ErrorResponse erro = new ErrorResponse(
                HttpStatus.BAD_REQUEST.value(),
                "Dados inválidos: " + mensagem,
                LocalDateTime.now()
        );
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(erro);
    }

    /**
     * Trata qualquer outra exceção não prevista → HTTP 500
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleGeneric(Exception ex) {
        ErrorResponse erro = new ErrorResponse(
                HttpStatus.INTERNAL_SERVER_ERROR.value(),
                "Erro interno: " + ex.getMessage(),
                LocalDateTime.now()
        );
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(erro);
    }
}
