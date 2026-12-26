package br.com.barbearia.service;

import br.com.barbearia.domain.Entidade;
import br.com.barbearia.repository.Repositorio;
import java.util.List;

public class CadastroService<T extends Entidade> {
    private final Repositorio<T> repositorio;

    public CadastroService(Repositorio<T> repositorio) {
        this.repositorio = repositorio;
    }

    public long criar(T item) {
        if (item.id() != 0) {
            throw new IllegalArgumentException("O banco gera o ID de novos registros.");
        }
        validar(item);
        return repositorio.inserir(item);
    }

    public T buscar(long id) {
        validarId(id);
        return repositorio.buscar(id).orElseThrow(() -> ausente(id));
    }

    public List<T> listar() {
        return repositorio.listar();
    }

    public void atualizar(T item) {
        validarId(item.id());
        validar(item);
        if (!repositorio.atualizar(item)) {
            throw ausente(item.id());
        }
    }

    public void excluir(long id) {
        validarId(id);
        if (!repositorio.excluir(id)) {
            throw ausente(id);
        }
    }

    protected void validar(T item) {
        // Especializações podem verificar regras que envolvem outros cadastros.
    }

    private void validarId(long id) {
        if (id <= 0) {
            throw new IllegalArgumentException("O ID deve ser positivo.");
        }
    }

    private IllegalArgumentException ausente(long id) {
        return new IllegalArgumentException("Registro " + id + " não encontrado.");
    }
}
