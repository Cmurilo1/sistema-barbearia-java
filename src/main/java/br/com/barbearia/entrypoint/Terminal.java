package br.com.barbearia.entrypoint;

import br.com.barbearia.domain.*;
import br.com.barbearia.repository.ErroPersistencia;
import br.com.barbearia.service.CadastroService;

import java.io.PrintStream;
import java.util.NoSuchElementException;
import java.util.Scanner;
import java.util.function.Function;
import java.util.function.LongFunction;

public final class Terminal {
    private final Scanner entrada;
    private final PrintStream saida;
    private final CadastroService<Cliente> clientes;
    private final CadastroService<Servico> servicos;
    private final CadastroService<Agendamento> agenda;

    public Terminal(Scanner entrada, PrintStream saida, CadastroService<Cliente> clientes,
                    CadastroService<Servico> servicos, CadastroService<Agendamento> agenda) {
        this.entrada = entrada;
        this.saida = saida;
        this.clientes = clientes;
        this.servicos = servicos;
        this.agenda = agenda;
    }

    public void executar() {
        try {
            while (true) {
                switch (ler("Barbearia | 1 Clientes | 2 Serviços | 3 Agendamentos | 0 Sair")) {
                    case "1" -> menu("Clientes", clientes, id -> new Cliente(id, ler("Nome")),
                            c -> c.id() + " - " + c.nome());
                    case "2" -> menu("Serviços", servicos, id -> new Servico(id, ler("Nome")),
                            s -> s.id() + " - " + s.nome());
                    case "3" -> menu("Agendamentos", agenda, this::lerAgendamento,
                            a -> "%d - %dh | Cliente #%d | Serviço #%d".formatted(
                                    a.id(), a.horario(), a.clienteId(), a.servicoId()));
                    case "0" -> { return; }
                    default -> saida.println("Opção inválida.");
                }
            }
        } catch (NoSuchElementException fim) {
            saida.println("Entrada encerrada.");
        }
    }

    private <T extends Entidade> void menu(String titulo, CadastroService<T> cadastro,
                                          LongFunction<T> formulario, Function<T, String> formato) {
        while (true) {
            try {
                String opcao = ler(titulo + " | 1 Criar | 2 Listar | 3 Buscar | 4 Editar | 5 Excluir | 0 Voltar");
                switch (opcao) {
                    case "1" -> saida.println("Criado com ID " + cadastro.criar(formulario.apply(0)));
                    case "2" -> {
                        var itens = cadastro.listar();
                        if (itens.isEmpty()) {
                            saida.println("Nenhum registro.");
                        }
                        itens.forEach(item -> saida.println(formato.apply(item)));
                    }
                    case "3" -> saida.println(formato.apply(cadastro.buscar(id("ID"))));
                    case "4" -> {
                        T atual = cadastro.buscar(id("ID"));
                        saida.println(formato.apply(atual));
                        cadastro.atualizar(formulario.apply(atual.id()));
                        saida.println("Atualizado.");
                    }
                    case "5" -> {
                        T atual = cadastro.buscar(id("ID"));
                        if (ler("Excluir " + formato.apply(atual) + "? [s/N]").equalsIgnoreCase("s")) {
                            cadastro.excluir(atual.id());
                            saida.println("Excluído.");
                        }
                    }
                    case "0" -> { return; }
                    default -> saida.println("Opção inválida.");
                }
            } catch (NumberFormatException erro) {
                saida.println("Informe um número inteiro válido.");
            } catch (IllegalArgumentException | ErroPersistencia erro) {
                saida.println(erro.getMessage());
            }
        }
    }

    private Agendamento lerAgendamento(long id) {
        return new Agendamento(id, id("ID do cliente"), id("ID do serviço"),
                Integer.parseInt(ler("Horário (9 a 19)")));
    }

    private long id(String campo) {
        return Long.parseLong(ler(campo));
    }

    private String ler(String mensagem) {
        saida.println(mensagem);
        return entrada.nextLine().strip();
    }
}
