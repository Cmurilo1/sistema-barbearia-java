package br.com.barbearia.repository.jdbc;

import br.com.barbearia.domain.Cliente;

import javax.sql.DataSource;
import java.sql.ResultSet;
import java.sql.SQLException;

public final class ClienteRepository extends RepositorioJdbc<Cliente> {
    public ClienteRepository(DataSource banco) {
        super(banco, "clientes", "id");
    }

    @Override
    protected Cliente mapear(ResultSet linha) throws SQLException {
        return new Cliente(linha.getLong("id"), linha.getString("nome"));
    }

    @Override
    public long inserir(Cliente item) {
        return inserirComId("INSERT INTO clientes (nome) VALUES (?)",
                item.nome());
    }

    @Override
    public boolean atualizar(Cliente item) {
        return executar("UPDATE clientes SET nome = ? WHERE id = ?",
                item.nome(), item.id());
    }
}
