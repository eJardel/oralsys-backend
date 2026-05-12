package com.oralsys.oralsys.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.oralsys.oralsys.model.Produto;


@Repository
public interface ProdutoRepository extends JpaRepository<Produto, Long> {
	// Filtra produtos com quantidade menor que o valor informado
	List<Produto> findByQuantidadeLessThan(Integer quantidade);
	

}