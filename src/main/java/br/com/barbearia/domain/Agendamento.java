package br.com.barbearia.domain;

public record Agendamento(long id, long clienteId, long servicoId, int horario) implements Entidade {
    public Agendamento {
        if (clienteId <= 0 || servicoId <= 0) {
            throw new IllegalArgumentException("Informe IDs positivos para cliente e serviço.");
        }
        if (horario < 9 || horario > 19) {
            throw new IllegalArgumentException("Horário fora do funcionamento (9h às 19h).");
        }
    }
}
