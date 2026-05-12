package com.oralsys.oralsys.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.oralsys.oralsys.model.Exame;

public interface ExameRepository extends JpaRepository<Exame, Long> {
    // Busca todos os exames do paciente pelo ID dele
    List<Exame> findByPacienteId(Long pacienteId);
}