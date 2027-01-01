package br.com.barbearia;

import br.com.barbearia.config.Banco;
import br.com.barbearia.domain.*;
import br.com.barbearia.repository.ErroPersistencia;
import br.com.barbearia.repository.jdbc.*;
import br.com.barbearia.service.*;
import org.junit.jupiter.api.Test;

import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class BarbeariaIT {
    @Test
    void migraDuasVezesEExecutaCrudEmBancoNovo() {
        assertEquals("true", System.getenv("BARBEARIA_TESTE_ISOLADO"), "Use make integration");
        var banco = Banco.configurar();
        Banco.migrar(banco);
        var clientesRepo = new ClienteRepository(banco);
        var servicosRepo = new ServicoRepository(banco);
        var clientes = new CadastroService<>(clientesRepo);
        var servicos = new CadastroService<>(servicosRepo);
        var agenda = new AgendamentoService(new AgendamentoRepository(banco), clientesRepo, servicosRepo);

        long c = clientes.criar(new Cliente(0, "Ana"));
        long s = servicos.criar(new Servico(0, "Corte"));
        clientes.atualizar(new Cliente(c, "Ana Maria"));
        servicos.atualizar(new Servico(s, "Barba"));
        assertEquals("Ana Maria", clientes.buscar(c).nome());
        assertEquals("Barba", servicos.buscar(s).nome());
        assertEquals(List.of(clientes.buscar(c)), clientes.listar());
        assertEquals(List.of(servicos.buscar(s)), servicos.listar());
        assertThrows(ErroPersistencia.class, () -> servicos.criar(new Servico(0, "Barba")));

        long a = agenda.criar(new Agendamento(0, c, s, 9));
        Banco.migrar(banco);
        assertEquals(new Agendamento(a, c, s, 9), agenda.buscar(a));
        assertThrows(ErroPersistencia.class, () -> agenda.criar(new Agendamento(0, c, s, 9)));
        assertThrows(ErroPersistencia.class, () -> clientes.excluir(c));
        assertThrows(ErroPersistencia.class, () -> servicos.excluir(s));
        assertThrows(IllegalArgumentException.class, () -> agenda.criar(new Agendamento(0, c + 1, s, 10)));
        assertThrows(IllegalArgumentException.class, () -> agenda.criar(new Agendamento(0, c, s + 1, 10)));

        agenda.atualizar(new Agendamento(a, c, s, 19));
        long b = agenda.criar(new Agendamento(0, c, s, 9));
        assertThrows(ErroPersistencia.class, () -> agenda.atualizar(new Agendamento(b, c, s, 19)));
        assertEquals(List.of(new Agendamento(b, c, s, 9), new Agendamento(a, c, s, 19)), agenda.listar());
        agenda.excluir(a);
        agenda.excluir(b);
        clientes.excluir(c);
        servicos.excluir(s);
        assertTrue(agenda.listar().isEmpty());
        assertThrows(IllegalArgumentException.class, () -> clientes.buscar(c));
        assertThrows(IllegalArgumentException.class, () -> servicos.excluir(s));
        assertThrows(IllegalArgumentException.class, () -> clientes.atualizar(new Cliente(c, "Ana")));
    }
}
