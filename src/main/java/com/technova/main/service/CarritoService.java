package com.technova.main.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.technova.main.model.Carrito;
import com.technova.main.model.DetalleCarrito;
import com.technova.main.model.Producto;
import com.technova.main.model.Usuario;
import com.technova.main.repository.CarritoRepository;
import com.technova.main.repository.ProductoRepository;
import com.technova.main.repository.UsuarioRepository;

@Service
public class CarritoService {
	
	@Autowired
	private CarritoRepository carritoRepository;
	
	@Autowired
	private UsuarioRepository usuarioRepository;
	
	@Autowired
	private ProductoRepository productoRepository;
	
	
	public Carrito obtenerCarrito(Long usuarioId) {
		Usuario usuario = usuarioRepository.findById(usuarioId)
				.orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
		
		return carritoRepository.findByUsuario(usuario)
				.orElseGet(() -> {
					Carrito nuevo = new Carrito();
					nuevo.setUsuario(usuario);
					return carritoRepository.save(nuevo);
				});
	}
	
	@Transactional
	public Carrito agregarProducto(Long usuarioId, Long productoId, Integer cantidad) {
		if(cantidad <= 0) throw new RuntimeException("Cantidad debe ser mayor a 0");
		
		Producto producto = productoRepository.findById(productoId)
				.orElseThrow(() -> new RuntimeException("Producto no encontrado"));
		Carrito carrito = obtenerCarrito(usuarioId);
		
		// Revisar si el producto ya esta en el carrito
		Optional<DetalleCarrito> detalleExistente = carrito.getDetalles()
				.stream()
				.filter(d -> d.getProducto().getId().equals(productoId))
				.findFirst();
		
		if (detalleExistente.isPresent()) {
			DetalleCarrito detalle = detalleExistente.get();
			detalle.setCantidad(detalle.getCantidad() + cantidad);
		} else {
			DetalleCarrito detalle = new DetalleCarrito();
			detalle.setCarrito(carrito);
			detalle.setProducto(producto);
			detalle.setCantidad(cantidad);
			carrito.getDetalles().add(detalle);
		}
		
		return carritoRepository.save(carrito);
	}
	
	
	@Transactional
	public Carrito actualizarCantidad(Long usuarioId, Long productoId, Integer cantidad) {
		if(cantidad <= 0) throw new RuntimeException("Cantidad debe ser mayor a 0");
		
		Carrito carrito = obtenerCarrito(usuarioId);
		
		DetalleCarrito detalle = carrito.getDetalles()
				.stream()
				.filter(d -> d.getProducto().getId().equals(productoId))
				.findFirst()
				.orElseThrow(() -> new RuntimeException("Producto no encontrado en el carrito"));
		
		detalle.setCantidad(cantidad);
		return carritoRepository.save(carrito);
	}
	
	
	@Transactional
	public Carrito eliminarProducto(Long usuarioId, Long productoId) {
		Carrito carrito = obtenerCarrito(usuarioId);
		carrito.getDetalles().removeIf(d -> d.getProducto().getId().equals(productoId));
		return carritoRepository.save(carrito);
	}
	
}