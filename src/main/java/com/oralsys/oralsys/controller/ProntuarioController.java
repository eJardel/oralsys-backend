package com.oralsys.oralsys.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.oralsys.oralsys.model.Prontuario;
import com.oralsys.oralsys.repository.ProntuarioRepository;

@RestController
@RequestMapping("/prontuarios")
@CrossOrigin("*")
public class ProntuarioController {

    @Autowired
    private ProntuarioRepository repository;

    @GetMapping("/paciente/{id}")
    public List<Prontuario> buscarPorPaciente(@PathVariable Long id) {
        return repository.findByPacienteId(id);
    }

    @PostMapping
    public Prontuario salvar(@RequestBody Prontuario prontuario) {
        return repository.save(prontuario);
    }
}