package br.com.projecao.eventos.exception;

// Esta exceção será usada quando um recurso (ex: Evento, Local) não for encontrado
public class RecursoNaoEncontradoException extends RuntimeException {

    public RecursoNaoEncontradoException(String message) {
        super(message);
    }
}