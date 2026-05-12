package com.oralsys.oralsys.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.oralsys.oralsys.model.Fornecedor;

public interface FornecedorRepository extends JpaRepository<Fornecedor, Long> {
}