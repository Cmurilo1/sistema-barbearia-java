package br.com.barbearia;

import br.com.barbearia.domain.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

class DominioTest {
    @ParameterizedTest
    @ValueSource(ints = {9, 15, 19})
    void aceitaHorarioDeFuncionamento(int hora) {
        assertEquals(hora, new Agendamento(0, 1, 2, hora).horario());
    }

    @ParameterizedTest
    @ValueSource(ints = {8, 20})
    void recusaHorarioForaDoFuncionamento(int hora) {
        assertThrows(IllegalArgumentException.class, () -> new Agendamento(0, 1, 2, hora));
    }

    @Test
    void exigeReferenciasPositivas() {
        assertThrows(IllegalArgumentException.class, () -> new Agendamento(0, 0, 2, 10));
        assertThrows(IllegalArgumentException.class, () -> new Agendamento(0, 1, -1, 10));
    }

    @Test
    void validaNomes() {
        assertEquals("João", new Cliente(0, " João ").nome());
        assertEquals("Corte", new Servico(0, " Corte ").nome());
        assertThrows(IllegalArgumentException.class, () -> new Cliente(0, "  "));
        assertThrows(IllegalArgumentException.class, () -> new Servico(0, null));
        assertThrows(IllegalArgumentException.class, () -> new Servico(0, "a".repeat(121)));
    }
}
