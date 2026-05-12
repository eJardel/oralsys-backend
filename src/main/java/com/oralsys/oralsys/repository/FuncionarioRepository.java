package com.oralsys.oralsys.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.oralsys.oralsys.model.Funcionario;

public interface FuncionarioRepository extends JpaRepository<Funcionario, Long> {
}