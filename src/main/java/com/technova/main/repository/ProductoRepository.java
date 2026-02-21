package com.technova.main.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.technova.main.model.Producto;

@Repository
public interface ProductoRepository extends JpaRepository<Producto, Long>{

	List<Producto> findByActivoTrue();
	
	List<Producto> findByCategoriaIdAndActivoTrue(Long categoriaId);
	
	List<Producto> findTop8ByOrderByFechaCreacionDesc();
	
	List<Producto> findTop6ByCategoriaIdOrderByFechaCreacionDesc(Long categoriaId);
	
}
