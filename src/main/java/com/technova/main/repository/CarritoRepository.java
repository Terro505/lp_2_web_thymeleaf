package com.technova.main.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.technova.main.model.Carrito;
import com.technova.main.model.Usuario;

@Repository
public interface CarritoRepository extends JpaRepository<Carrito, Long> {
	
	Optional<Carrito> findByUsuario(Usuario usuario);
	
}
