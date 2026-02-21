package com.technova.main.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.technova.main.service.CategoriaService;
import com.technova.main.service.ProductoService;

@Controller
public class HomeController {

	@Autowired
	private ProductoService productoService;
	
	@Autowired
	private CategoriaService categoriaService;
	
	@GetMapping("/")
    public String home(Model model) {
        model.addAttribute("productos", productoService.listarUltimos());
        model.addAttribute("categorias", categoriaService.listarCategorias());
        return "home";
    }
	
}
