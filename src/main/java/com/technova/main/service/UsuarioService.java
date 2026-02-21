package com.technova.main.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.technova.main.model.Rol;
import com.technova.main.model.Usuario;
import com.technova.main.repository.UsuarioRepository;

@Service
public class UsuarioService {
	
	@Autowired
	private UsuarioRepository usuarioRepository;
	
	public Usuario registrar(Usuario usuario) {
		return usuarioRepository.save(usuario);
	}
	
	public Usuario login(String email, String password) {
		Usuario usuario = usuarioRepository.findByEmail(email)
				.orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
		
		if (!usuario.getPassword().equals(password)) {
			throw new RuntimeException("Constraseña incorrecta");
		}
		
		return usuario;
	}
	
	public Usuario loginCliente(String email, String password) {
		Usuario usuario = login(email, password);
		
		if(usuario.getRol() != Rol.CLIENTE) {
			throw new RuntimeException("No es usuario cliente");
		}
		
		return usuario;
	}
	
	public Usuario loginAdmin(String email, String password) {
		Usuario usuario = login(email, password);
		
		if(usuario.getRol() != Rol.ADMIN) {
			throw new RuntimeException("No es usuario cliente");
		}
		
		return usuario;
	}
	
}