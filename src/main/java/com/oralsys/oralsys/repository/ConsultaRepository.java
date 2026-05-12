package com.oralsys.oralsys.repository;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.oralsys.oralsys.model.Consulta;

public interface ConsultaRepository extends JpaRepository<Consulta, Long> {
	// No ConsultaRepository.java
	List<Consulta> findByDataBetween(LocalDateTime inicio, LocalDateTime fim);
}