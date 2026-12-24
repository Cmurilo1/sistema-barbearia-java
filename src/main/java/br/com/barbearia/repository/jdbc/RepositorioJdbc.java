package br.com.barbearia.repository.jdbc;

import br.com.barbearia.repository.ErroPersistencia;
import br.com.barbearia.repository.Repositorio;

import javax.sql.DataSource;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

abstract class RepositorioJdbc<T> implements Repositorio<T> {
    private final DataSource banco;
    private final String tabela;
    private final String ordem;

    RepositorioJdbc(DataSource banco, String tabela, String ordem) {
        this.banco = banco;
        this.tabela = tabela;
        this.ordem = ordem;
    }

    protected abstract T mapear(ResultSet linha) throws SQLException;

    @Override
    public Optional<T> buscar(long id) {
        return consultar("SELECT * FROM " + tabela + " WHERE id = ?", id).stream().findFirst();
    }

    @Override
    public List<T> listar() {
        return consultar("SELECT * FROM " + tabela + " ORDER BY " + ordem);
    }

    private List<T> consultar(String sql, Object... valores) {
        try (var conexao = banco.getConnection();
             var comando = conexao.prepareStatement(sql)) {
            preencher(comando, valores);
            try (var linhas = comando.executeQuery()) {
                List<T> itens = new ArrayList<>();
                while (linhas.next()) {
                    itens.add(mapear(linhas));
                }
                return itens;
            }
        } catch (SQLException erro) {
            throw traduzir(erro);
        }
    }

    protected long inserirComId(String sql, Object... valores) {
        try (var conexao = banco.getConnection();
             var comando = conexao.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            preencher(comando, valores);
            comando.executeUpdate();
            try (var ids = comando.getGeneratedKeys()) {
                if (!ids.next()) {
                    throw new SQLException("ID não retornado pelo banco.");
                }
                return ids.getLong(1);
            }
        } catch (SQLException erro) {
            throw traduzir(erro);
        }
    }

    @Override
    public boolean excluir(long id) {
        return executar("DELETE FROM " + tabela + " WHERE id = ?", id);
    }

    protected boolean executar(String sql, Object... valores) {
        try (var conexao = banco.getConnection();
             var comando = conexao.prepareStatement(sql)) {
            preencher(comando, valores);
            return comando.executeUpdate() == 1;
        } catch (SQLException erro) {
            throw traduzir(erro);
        }
    }

    private void preencher(PreparedStatement comando, Object[] valores) throws SQLException {
        for (int i = 0; i < valores.length; i++) {
            comando.setObject(i + 1, valores[i]);
        }
    }

    private ErroPersistencia traduzir(SQLException erro) {
        String mensagem = switch (erro.getErrorCode()) {
            case 1062 -> tabela.equals("agendamentos")
                    ? "Esse horário já está ocupado." : "Serviço já cadastrado.";
            case 1451 -> "Existe agendamento vinculado a este cadastro.";
            case 1452 -> "Cliente ou serviço inexistente.";
            default -> "Falha ao acessar o banco de dados (código " + erro.getErrorCode() + ").";
        };
        return new ErroPersistencia(mensagem, erro);
    }
}
