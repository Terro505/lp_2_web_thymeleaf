package com.technova.main.model;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;

@Entity
public class Carrito {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@OneToOne
	@JoinColumn(name = "usuario_id", nullable = false, unique = true)
	private Usuario usuario;
	
	@OneToMany(
			mappedBy = "carrito", // La FK está en DetalleCarrito
			cascade = CascadeType.ALL, // Propaga operaciones(save, delete, update) al hijo
			orphanRemoval = true, // Si quitas un detalle de la lista, se elimina de la base
			fetch = FetchType.EAGER // Cuándo se cargan los datos: EAGER - inmediatamente
	)
	private List<DetalleCarrito> detalles = new ArrayList<>();
	
	
	public Carrito() {
		super();
	}

	public Carrito(Long id, Usuario usuario, List<DetalleCarrito> detalles) {
		super();
		this.id = id;
		this.usuario = usuario;
		this.detalles = detalles;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Usuario getUsuario() {
		return usuario;
	}

	public void setUsuario(Usuario usuario) {
		this.usuario = usuario;
	}

	public List<DetalleCarrito> getDetalles() {
		return detalles;
	}

	public void setDetalles(List<DetalleCarrito> detalles) {
		this.detalles = detalles;
	}
	
	public Double getTotal() {
		return detalles.stream().mapToDouble(DetalleCarrito::getSubtotal).sum();
	}
	
}