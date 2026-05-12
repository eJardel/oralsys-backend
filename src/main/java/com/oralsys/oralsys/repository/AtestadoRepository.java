package com.oralsys.oralsys.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.oralsys.oralsys.model.Atestado;

public interface AtestadoRepository extends JpaRepository<Atestado, Long> {
    // Busca todos os atestados emitidos para aquele paciente
    List<Atestado> findByPacienteId(Long pacienteId);
}