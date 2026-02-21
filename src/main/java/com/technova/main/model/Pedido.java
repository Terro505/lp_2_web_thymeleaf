package com.technova.main.model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;

@Entity
public class Pedido {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@ManyToOne
	@JoinColumn(name = "usuario_id", nullable = false)
	private Usuario usuario;
	
	private LocalDateTime fecha;
	
	@Enumerated(EnumType.STRING)
	private EstadoPedido estado;
	
	private Double total;
	
	@OneToMany(
			mappedBy = "pedido", 
			cascade = CascadeType.ALL, 
			orphanRemoval = true, 
			fetch = FetchType.EAGER
	)
	private List<DetallePedido> detalles = new ArrayList<>();
	
	
	public Pedido() {
		super();
	}

	public Pedido(Long id, Usuario usuario, LocalDateTime fecha, EstadoPedido estado, Double total,
			List<DetallePedido> detalles) {
		super();
		this.id = id;
		this.usuario = usuario;
		this.fecha = fecha;
		this.estado = estado;
		this.total = total;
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

	public LocalDateTime getFecha() {
		return fecha;
	}

	public void setFecha(LocalDateTime fecha) {
		this.fecha = fecha;
	}

	public EstadoPedido getEstado() {
		return estado;
	}

	public void setEstado(EstadoPedido estado) {
		this.estado = estado;
	}

	public List<DetallePedido> getDetalles() {
		return detalles;
	}

	public void setDetalles(List<DetallePedido> detalles) {
		this.detalles = detalles;
	}
	
	public Double getTotal() {
		return detalles.stream().mapToDouble(DetallePedido::getSubtotal).sum();
	}
	
}