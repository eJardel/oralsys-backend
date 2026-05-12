package com.oralsys.oralsys.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.oralsys.oralsys.model.Exame;
import com.oralsys.oralsys.repository.ExameRepository;

@RestController
@RequestMapping("/exames")
@CrossOrigin("*")
public class ExameController {

    @Autowired
    private ExameRepository repository;

    @GetMapping
    public List<Exame> listar() {
        return repository.findAll();
    }

    @PostMapping
    public Exame salvar(@RequestBody Exame exame) {
        return repository.save(exame);
    }

    // Busca todos os exames de um paciente específico (Histórico de Imagens/Laudos)
    @GetMapping("/paciente/{id}")
    public List<Exame> buscarPorPaciente(@PathVariable Long id) {
        return repository.findByPacienteId(id);
    }
}