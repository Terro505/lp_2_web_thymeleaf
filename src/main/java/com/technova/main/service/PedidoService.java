package com.technova.main.service;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.technova.main.model.Carrito;
import com.technova.main.model.DetalleCarrito;
import com.technova.main.model.DetallePedido;
import com.technova.main.model.EstadoPedido;
import com.technova.main.model.Pedido;
import com.technova.main.model.Producto;
import com.technova.main.model.Usuario;
import com.technova.main.repository.CarritoRepository;
import com.technova.main.repository.PedidoRepository;
import com.technova.main.repository.ProductoRepository;
import com.technova.main.repository.UsuarioRepository;



@Service
public class PedidoService {
	
	@Autowired
	private PedidoRepository pedidoRepository;
	
	@Autowired
	private CarritoRepository carritoRepository;
	
	@Autowired
	private ProductoRepository productoRepository;
	
	@Autowired
	private UsuarioRepository usuarioRepository;
	
	@Transactional
	public Pedido generarPedido(Long usuarioId) {
		
		Usuario usuario = usuarioRepository.findById(usuarioId)
				.orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
		
		Carrito carrito = carritoRepository.findByUsuario(usuario)
				.orElseThrow(() -> new RuntimeException("Carrito vacio"));
		
		if (carrito.getDetalles().isEmpty()) {
			throw new RuntimeException("El carrito esta vacio");
		}
		
		// Crear pedido
		Pedido pedido = new Pedido();
		pedido.setUsuario(usuario);
		pedido.setFecha(LocalDateTime.now());
		pedido.setEstado(EstadoPedido.PENDIENTE);
		
		for (DetalleCarrito detalleCarrito : carrito.getDetalles()) {
			
			Producto producto = detalleCarrito.getProducto();
			
			// Validar stock
			if (producto.getStock() < detalleCarrito.getCantidad()) {
				throw new RuntimeException("Stock insuficiente para el producto: " + producto.getNombre());
			}
			
			// Descontar stock
			producto.setStock(producto.getStock() - detalleCarrito.getCantidad());
			
			// Crear detalle pedido
			DetallePedido detallePedido = new DetallePedido();
			detallePedido.setPedido(pedido);
			detallePedido.setProducto(producto);
			detallePedido.setCantidad(detalleCarrito.getCantidad());
			detallePedido.setPrecioUnitario(producto.getPrecio());
			
			pedido.getDetalles().add(detallePedido);
		}
		
		carrito.getDetalles().clear();
		
		return pedidoRepository.save(pedido);
	}
}
