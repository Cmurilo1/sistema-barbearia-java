
import java.util.Scanner;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;

public class Barbearia {
    public static void main(String[] args) throws SQLException {
        Scanner teclado = new Scanner(System.in);

        System.out.println("Nome do cliente:");
        String cliente = teclado.nextLine();

        System.out.println("Servico:");
        String servico = teclado.nextLine();

        System.out.println("Horario:");
        int horario = teclado.nextInt();

        if (horario >= 9 && horario <= 19) {
            System.out.println("Agendado!");
            System.out.println("Cliente: " + cliente);
            System.out.println("Servico: " + servico);
            System.out.println("Horario: " + horario + "h");
            String url = "jdbc:mysql://localhost:3306/barbearia";
            String usuario = System.getenv("BARBEARIA_DB_USUARIO");
            String senha = System.getenv("BARBEARIA_DB_SENHA");

            if (usuario == null || senha == null) {
                System.out.println("Faltou configurar usuario e senha do banco no terminal.");
            } else {
                try (Connection conexao = DriverManager.getConnection(url, usuario, senha);
                        PreparedStatement comando = conexao.prepareStatement(
                                "INSERT INTO agendamentos (cliente, servico, horario) VALUES (?, ?, ?)")) {
                    comando.setString(1, cliente);
                    comando.setString(2, servico);
                    comando.setInt(3, horario);
                    comando.executeUpdate();
                    System.out.println("Agendamento salvo no banco.");
                } catch (SQLIntegrityConstraintViolationException e) {
                    System.out.println("Esse horário já está ocupado. Escolha outro horário.");
                }
            }
        } else {
            System.out.println("Horario fora do funcionamento. Abrimos das 9h as 19h.");
        }
    }
}