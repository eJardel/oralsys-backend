package com.oralsys.oralsys.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.oralsys.oralsys.model.Fornecedor;
import com.oralsys.oralsys.repository.FornecedorRepository;

@RestController
@RequestMapping("/fornecedores")
@CrossOrigin("*")
public class FornecedorController {
    @Autowired
    private FornecedorRepository repository;

    @GetMapping
    public List<Fornecedor> listar() {
        return repository.findAll();
    }

    @PostMapping
    public Fornecedor salvar(@RequestBody Fornecedor fornecedor) {
        return repository.save(fornecedor);
    }
}