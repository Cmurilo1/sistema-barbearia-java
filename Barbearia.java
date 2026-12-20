import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;


public class Barbearia {
   public static void main(String[] args) throws IOException {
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
FileWriter arquivo = new FileWriter("agendamentos.txt", true);
arquivo.write(cliente + " - " + servico + " - " + horario + "h\n");
arquivo.close();
System.out.println("Agendamento salvo no arquivo.");
} else {
    System.out.println("Horario fora do funcionamento. Abrimos das 9h as 19h.");
}
    }
}