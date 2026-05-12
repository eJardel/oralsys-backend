package com.oralsys.oralsys.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.oralsys.oralsys.model.Faturamento;
import com.oralsys.oralsys.repository.FaturamentoRepository;

@RestController // <-- VERIFIQUE ISSO
@RequestMapping("/faturamentos") // <-- VERIFIQUE ISSO
@CrossOrigin("*")
public class FaturamentoController {

    @Autowired
    private FaturamentoRepository repository;

    @GetMapping
    public List<Faturamento> listar() {
        return repository.findAll();
    }

    @PostMapping
    public Faturamento salvar(@RequestBody Faturamento faturamento) {
        return repository.save(faturamento);
    }
}