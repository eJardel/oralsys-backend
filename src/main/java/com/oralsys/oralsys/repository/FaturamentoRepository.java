package com.oralsys.oralsys.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.oralsys.oralsys.model.Faturamento;

@Repository
public interface FaturamentoRepository extends JpaRepository<Faturamento, Long> {


	List<Faturamento> findAll();

	Faturamento save(Faturamento faturamento);

}
