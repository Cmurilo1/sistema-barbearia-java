package br.com.barbearia.repository;

import java.util.List;
import java.util.Optional;

public interface Repositorio<T> {
    long inserir(T item);
    Optional<T> buscar(long id);
    List<T> listar();
    boolean atualizar(T item);
    boolean excluir(long id);
}
