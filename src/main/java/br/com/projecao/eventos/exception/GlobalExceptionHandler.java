package br.com.projecao.eventos.exception;

import br.com.projecao.eventos.dto.ApiErrorDTO; // Importe o DTO
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.time.LocalDateTime;

// Esta anotação torna a classe um "conselheiro" global para todos os Controllers
@ControllerAdvice
public class GlobalExceptionHandler {

    /**
     * Captura exceções de RecursoNaoEncontradoException (404 Not Found)
     */
    @ExceptionHandler(RecursoNaoEncontradoException.class)
    public ResponseEntity<ApiErrorDTO> handleRecursoNaoEncontrado(RecursoNaoEncontradoException ex) {

        ApiErrorDTO errorResponse = new ApiErrorDTO(
                ex.getMessage(),
                HttpStatus.NOT_FOUND.value(), // 404
                LocalDateTime.now()
        );

        return new ResponseEntity<>(errorResponse, HttpStatus.NOT_FOUND);
    }

    /**
     * Captura exceções de RegraDeNegocioException (400 Bad Request)
     */
    @ExceptionHandler(RegraDeNegocioException.class)
    public ResponseEntity<ApiErrorDTO> handleRegraDeNegocio(RegraDeNegocioException ex) {

        ApiErrorDTO errorResponse = new ApiErrorDTO(
                ex.getMessage(),
                HttpStatus.BAD_REQUEST.value(), // 400
                LocalDateTime.now()
        );

        return new ResponseEntity<>(errorResponse, HttpStatus.BAD_REQUEST);
    }

    // Você pode adicionar outros handlers aqui, como para validação (@Valid)
    // @ExceptionHandler(MethodArgumentNotValidException.class)
    // ...
}