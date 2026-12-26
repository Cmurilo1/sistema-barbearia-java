package br.com.barbearia.domain;

public record Cliente(long id, String nome) implements Entidade {
    public Cliente {
        if (nome == null || nome.isBlank() || nome.strip().length() > 120) {
            throw new IllegalArgumentException("Informe um nome de 1 a 120 caracteres.");
        }
        nome = nome.strip();
    }
}
