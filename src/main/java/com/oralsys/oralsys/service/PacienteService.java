package com.oralsys.oralsys.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.oralsys.oralsys.model.Paciente;
import com.oralsys.oralsys.repository.PacienteRepository;

@Service
public class PacienteService {

    private final PacienteRepository repository;

    public PacienteService(PacienteRepository repository) {
        this.repository = repository;
    }

    public List<Paciente> listar() {
        return repository.findAll();
    }

    public Paciente salvar(Paciente paciente) {
        return repository.save(paciente);
    }
}