package com.technova.main.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.technova.main.model.Categoria;
import com.technova.main.repository.CategoriaRepository;

@Service
public class CategoriaService {
	
	@Autowired
	private CategoriaRepository categoriaRepository;
	
	public Categoria obtenerCategoria(Long categoriaId) {
		Categoria categoria = categoriaRepository.findById(categoriaId)
				.orElseThrow(() -> new RuntimeException("Categoria no encontrada"));
		
		return categoria;
	}
	
	public List<Categoria> listarCategorias() {
		return categoriaRepository.findAll();
	}
	
}
