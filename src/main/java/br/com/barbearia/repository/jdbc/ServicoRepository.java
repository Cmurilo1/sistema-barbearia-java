package br.com.barbearia.repository.jdbc;

import br.com.barbearia.domain.Servico;

import javax.sql.DataSource;
import java.sql.ResultSet;
import java.sql.SQLException;

public final class ServicoRepository extends RepositorioJdbc<Servico> {
    public ServicoRepository(DataSource banco) {
        super(banco, "servicos", "id");
    }

    @Override
    protected Servico mapear(ResultSet linha) throws SQLException {
        return new Servico(linha.getLong("id"), linha.getString("nome"));
    }

    @Override
    public long inserir(Servico item) {
        return inserirComId("INSERT INTO servicos (nome) VALUES (?)",
                item.nome());
    }

    @Override
    public boolean atualizar(Servico item) {
        return executar("UPDATE servicos SET nome = ? WHERE id = ?",
                item.nome(), item.id());
    }
}
