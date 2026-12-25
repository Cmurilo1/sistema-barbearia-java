package com.uhcodigo.barbeariaapi;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AgendamentoController {

    @GetMapping("/agendamentos")
    public String listar() {
        return "API da barbearia no ar!";
    }
}