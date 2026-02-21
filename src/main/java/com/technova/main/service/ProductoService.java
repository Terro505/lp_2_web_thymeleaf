package com.technova.main.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.technova.main.model.Producto;
import com.technova.main.repository.ProductoRepository;

@Service
public class ProductoService {
	
	@Autowired
	private ProductoRepository productoRepository;
	
	public List<Producto> listarActivos() {
		return productoRepository.findByActivoTrue();
	}
	
	public List<Producto> listarPorCategoria(Long categoriaId) {
		return productoRepository.findByCategoriaIdAndActivoTrue(categoriaId);
	}
	
	public Producto buscarPorId(Long id) {
		return productoRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Producto no encontrado"));
	}
	
	public List<Producto> listarUltimos() {
		return productoRepository.findTop8ByOrderByFechaCreacionDesc();
	}
	
	public List<Producto> listaUltimosPorCategoria(Long categoriaId) {
		return productoRepository.findTop6ByCategoriaIdOrderByFechaCreacionDesc(categoriaId);
	}
	
}
