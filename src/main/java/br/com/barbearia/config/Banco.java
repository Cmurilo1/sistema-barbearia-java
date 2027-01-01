package br.com.barbearia.config;

import com.mysql.cj.jdbc.MysqlDataSource;
import io.github.cdimascio.dotenv.Dotenv;
import org.flywaydb.core.Flyway;
import javax.sql.DataSource;

public final class Banco {
    private Banco() {}

    public static DataSource configurar() {
        Dotenv env = Dotenv.configure().ignoreIfMissing().load();
        var banco = new MysqlDataSource();
        banco.setServerName(env.get("BARBEARIA_DB_HOST", "127.0.0.1"));
        banco.setPort(Integer.parseInt(env.get("BARBEARIA_DB_PORTA", "3306")));
        banco.setDatabaseName("barbearia");
        banco.setUser(obrigatoria(env, "BARBEARIA_DB_USUARIO"));
        banco.setPassword(obrigatoria(env, "BARBEARIA_DB_SENHA"));
        return banco;
    }

    private static String obrigatoria(Dotenv env, String nome) {
        String valor = env.get(nome);
        if (valor == null || valor.isBlank()) {
            throw new IllegalStateException("Configure " + nome + " no ambiente ou no .env.");
        }
        return valor;
    }

    public static void migrar(DataSource banco) {
        Flyway.configure().dataSource(banco).load().migrate();
    }
}
