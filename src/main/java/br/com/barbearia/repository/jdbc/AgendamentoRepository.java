package br.com.barbearia.repository.jdbc;

import br.com.barbearia.domain.Agendamento;

import javax.sql.DataSource;
import java.sql.ResultSet;
import java.sql.SQLException;

public final class AgendamentoRepository extends RepositorioJdbc<Agendamento> {
    public AgendamentoRepository(DataSource banco) {
        super(banco, "agendamentos", "horario");
    }

    @Override
    protected Agendamento mapear(ResultSet linha) throws SQLException {
        return new Agendamento(linha.getLong("id"), linha.getLong("cliente_id"),
                linha.getLong("servico_id"), linha.getInt("horario"));
    }

    @Override
    public long inserir(Agendamento item) {
        return inserirComId("INSERT INTO agendamentos (cliente_id, servico_id, horario) VALUES (?, ?, ?)",
                item.clienteId(), item.servicoId(), item.horario());
    }

    @Override
    public boolean atualizar(Agendamento item) {
        return executar("UPDATE agendamentos SET cliente_id = ?, servico_id = ?, horario = ? WHERE id = ?",
                item.clienteId(), item.servicoId(), item.horario(), item.id());
    }
}
