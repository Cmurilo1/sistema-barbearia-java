package br.com.barbearia;

import br.com.barbearia.config.Banco;
import br.com.barbearia.entrypoint.Terminal;
import br.com.barbearia.repository.jdbc.AgendamentoRepository;
import br.com.barbearia.repository.jdbc.ClienteRepository;
import br.com.barbearia.repository.jdbc.ServicoRepository;
import br.com.barbearia.service.AgendamentoService;
import br.com.barbearia.service.CadastroService;
import java.util.Scanner;

public final class Main {
    public static void main(String[] args) {
        var banco = Banco.configurar();
        Banco.migrar(banco);
        if (args.length == 1 && args[0].equals("migrate")) {
            return;
        }

        var clientes = new ClienteRepository(banco);
        var servicos = new ServicoRepository(banco);
        var agenda = new AgendamentoService(new AgendamentoRepository(banco), clientes, servicos);
        var terminal = new Terminal(new Scanner(System.in), System.out,
                new CadastroService<>(clientes), new CadastroService<>(servicos), agenda);
        terminal.executar();
    }
}
