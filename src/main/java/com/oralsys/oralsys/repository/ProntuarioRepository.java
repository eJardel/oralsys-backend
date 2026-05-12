package com.oralsys.oralsys.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.oralsys.oralsys.model.Prontuario;

public interface ProntuarioRepository extends JpaRepository<Prontuario, Long> {
	// Busca todos os prontuários de um paciente específico
    List<Prontuario> findByPacienteId(Long pacienteId);
}