package com.oralsys.oralsys.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.oralsys.oralsys.model.Paciente;
import com.oralsys.oralsys.repository.PacienteRepository;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/pacientes")
public class PacienteController {

    private final PacienteRepository repository;

    public PacienteController(PacienteRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Paciente> listar() {
        return repository.findAll();
    }
    
    @GetMapping("/buscar/{nome}")
    public List<Paciente> buscarPorNome(@PathVariable String nome) {
        return repository.findByNomeContainingIgnoreCase(nome);
    }

   
    
    @PostMapping
    public ResponseEntity<?> salvar(@Valid @RequestBody Paciente paciente) {
        return ResponseEntity.ok(repository.save(paciente));
    }
    @PostMapping("/teste-carga")
    public String carregarDados() {
        for (int i = 0; i < 500; i++) {
            Paciente p = new Paciente();
            p.setNome("Paciente Teste " + i);
            // Usando o CPF que já funcionou antes para passar na validação @CPF
            p.setCpf("123.456.789-00"); 
            p.setEmail("teste" + i + "@oralsys.com");
            repository.save(p);
        }
        return "Carga de 500 pacientes concluída!";
    }
}