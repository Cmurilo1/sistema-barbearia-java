package br.com.barbearia.repository;

public class ErroPersistencia extends RuntimeException {
    public ErroPersistencia(String mensagem, Throwable causa) {
        super(mensagem, causa);
    }
}
