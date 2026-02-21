package com.technova.main.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.technova.main.service.CarritoService;

@Controller
@RequestMapping("/carrito")
public class CarritoController {

	@Autowired
	private CarritoService carritoService;
	
	@GetMapping("{usuarioId}")
	public String verCarrito(@PathVariable Long usuarioId, Model model) {
		model.addAttribute("carrito", carritoService.obtenerCarrito(usuarioId));
		return "carrito/carrito";
	}
	
	@PostMapping("/agregar")
	public String agregarProductos(
			@RequestParam Long usuarioId,
			@RequestParam Long productoId,
			@RequestParam Integer cantidad) {
		
		carritoService.agregarProducto(usuarioId, productoId, cantidad);
		return "redirect:/carrito/" + usuarioId;
	}
	
}
