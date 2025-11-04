package br.com.projecao.eventos.exception;

// Esta exceção será usada para violações de regras de negócio
public class RegraDeNegocioException extends RuntimeException {

    public RegraDeNegocioException(String message) {
        super(message);
    }
}