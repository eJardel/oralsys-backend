package com.oralsys.oralsys.controller;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.oralsys.oralsys.model.Consulta;
import com.oralsys.oralsys.repository.ConsultaRepository;

@RestController
@RequestMapping("/consultas") 
public class ConsultaController {

	private final ConsultaRepository repository;

	public ConsultaController(ConsultaRepository repository) {
		this.repository = repository;
	}

	@GetMapping
	public List<Consulta> listar() {
		return repository.findAll();
	}
	
	@GetMapping("/dia")
	public List<Consulta> buscarConsultasDoDia(@RequestParam("data") String data) {
	    // Isso aqui filtra do início ao fim do dia selecionado
	    LocalDateTime inicio = LocalDateTime.parse(data + "T00:00:00");
	    LocalDateTime fim = LocalDateTime.parse(data + "T23:59:59");
	    return repository.findByDataBetween(inicio, fim);
	}
	
	@GetMapping("/agenda/{data}")
	public List<Consulta> listarPorDia(@PathVariable String data) {
	    // Converte a String "2026-05-10" para o início e fim do dia
	    LocalDateTime inicio = LocalDateTime.parse(data + "T00:00:00");
	    LocalDateTime fim = LocalDateTime.parse(data + "T23:59:59");
	    
	    return repository.findByDataBetween(inicio, fim);
	}

	@PostMapping
	public Consulta agendar(@RequestBody Consulta consulta) {
		return repository.save(consulta);
	}
}