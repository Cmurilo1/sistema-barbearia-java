package com.uhcodigo.barbeariaapi;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "agendamentos")
public class Agendamento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String cliente;
    private String servico;
    private int horario;

    public Integer getId() {
        return id;
    }

    public String getCliente() {
        return cliente;
    }

    public String getServico() {
        return servico;
    }

    public int getHorario() {
        return horario;
    }
    public void setCliente(String cliente) {
    this.cliente = cliente;
}

public void setServico(String servico) {
    this.servico = servico;
}

public void setHorario(int horario) {
    this.horario = horario;
}
}