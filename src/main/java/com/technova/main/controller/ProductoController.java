package com.technova.main.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import com.technova.main.service.CategoriaService;
import com.technova.main.service.ProductoService;

@Controller
@RequestMapping("/productos")
public class ProductoController {

	@Autowired
	private ProductoService productoService;
	
	@Autowired
	private CategoriaService categoriaService;
	
	@GetMapping
	public String listar(Model model) {
		model.addAttribute("productos", productoService.listarActivos());
		model.addAttribute("categorias", categoriaService.listarCategorias());
		return "productos/catalogo";
	}
	
	@GetMapping("{id}")
	public String detalle(@PathVariable Long id, Model model) {
		model.addAttribute("producto", productoService.buscarPorId(id));
		return "productos/detalle";
	}
	
	@GetMapping("/catalogo/{id}")
	public String porCategoria(@PathVariable Long id, Model model) {
		model.addAttribute("categorias", categoriaService.listarCategorias());
		model.addAttribute("productos", productoService.listarPorCategoria(id));
		model.addAttribute("categoria", categoriaService.obtenerCategoria(id));
		model.addAttribute("ultimos", productoService.listaUltimosPorCategoria(id));
		return "productos/catalogo";
	}
	
	
}
