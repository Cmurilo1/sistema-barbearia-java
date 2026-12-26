package br.com.barbearia.service;

import br.com.barbearia.domain.Agendamento;
import br.com.barbearia.domain.Cliente;
import br.com.barbearia.domain.Servico;
import br.com.barbearia.repository.Repositorio;

public final class AgendamentoService extends CadastroService<Agendamento> {
    private final Repositorio<Cliente> clientes;
    private final Repositorio<Servico> servicos;

    public AgendamentoService(Repositorio<Agendamento> agenda, Repositorio<Cliente> clientes,
                              Repositorio<Servico> servicos) {
        super(agenda);
        this.clientes = clientes;
        this.servicos = servicos;
    }

    @Override
    protected void validar(Agendamento item) {
        if (clientes.buscar(item.clienteId()).isEmpty()) {
            throw new IllegalArgumentException("Cliente não encontrado.");
        }
        if (servicos.buscar(item.servicoId()).isEmpty()) {
            throw new IllegalArgumentException("Serviço não encontrado.");
        }
    }
}
