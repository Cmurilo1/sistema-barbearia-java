package com.uhcodigo.barbeariaapi;

import java.util.List;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AgendamentoController {

    private final AgendamentoRepository repository;

    public AgendamentoController(AgendamentoRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/agendamentos")
    public List<Agendamento> listar() {
        return repository.findAll();
    }
    @PostMapping("/agendamentos")
public ResponseEntity<?> agendar(@RequestBody Agendamento novo) {
    if (novo.getHorario() < 9 || novo.getHorario() > 19) {
        return ResponseEntity.badRequest()
                .body("Horario fora do funcionamento: agendamos das 9h as 19h.");
    }
    try {
        Agendamento salvo = repository.save(novo);
        return ResponseEntity.status(201).body(salvo);
    } catch (DataIntegrityViolationException e) {
        return ResponseEntity.status(409)
                .body("Horario ocupado: ja existe cliente nesse horario.");
    }
}
    @DeleteMapping("/agendamentos/{id}")
    public ResponseEntity<?> cancelar(@PathVariable Integer id) {
        if (!repository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        repository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
    @GetMapping("/agendamentos/{id}")
public ResponseEntity<?> buscar(@PathVariable Integer id) {
    return repository.findById(id)
            .<ResponseEntity<?>>map(ResponseEntity::ok)
            .orElseGet(() -> ResponseEntity.notFound().build());
}
@PutMapping("/agendamentos/{id}")
public ResponseEntity<?> editar(@PathVariable Integer id, @RequestBody Agendamento dados) {
    if (!repository.existsById(id)) {
        return ResponseEntity.notFound().build();
    }
    if (dados.getHorario() < 9 || dados.getHorario() > 19) {
        return ResponseEntity.badRequest()
                .body("Horario fora do funcionamento: agendamos das 9h as 19h.");
    }
    Agendamento existente = repository.findById(id).get();
    existente.setCliente(dados.getCliente());
    existente.setServico(dados.getServico());
    existente.setHorario(dados.getHorario());
    try {
        Agendamento salvo = repository.save(existente);
        return ResponseEntity.ok(salvo);
    } catch (DataIntegrityViolationException e) {
        return ResponseEntity.status(409)
                .body("Horario ocupado: ja existe cliente nesse horario.");
    }
}
}