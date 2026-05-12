package com.oralsys.oralsys.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.oralsys.oralsys.model.Consulta;
import com.oralsys.oralsys.repository.ConsultaRepository;

@Service
public class ConsultaService {

    private final ConsultaRepository repository;

    public ConsultaService(ConsultaRepository repository) {
        this.repository = repository;
    }

    public List<Consulta> listar() {
        return repository.findAll();
    }

    public Consulta salvar(Consulta consulta) {
        return repository.save(consulta);
    }
}