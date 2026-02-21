package com.technova.main.model;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class DetalleCarrito {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@JsonIgnore
	@ManyToOne
	@JoinColumn(name = "carrito_id", nullable = false)
	private Carrito carrito;
	
	@ManyToOne
	@JoinColumn(name = "producto_id", nullable = false)
	private Producto producto;
	
	private Integer cantidad;
	
	
	public DetalleCarrito() {
		super();
	}
	
	public DetalleCarrito(Long id, Carrito carrito, Producto producto, Integer cantidad) {
		super();
		this.id = id;
		this.carrito = carrito;
		this.producto = producto;
		this.cantidad = cantidad;
	}
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public Carrito getCarrito() {
		return carrito;
	}
	public void setCarrito(Carrito carrito) {
		this.carrito = carrito;
	}
	public Producto getProducto() {
		return producto;
	}
	public void setProducto(Producto producto) {
		this.producto = producto;
	}
	public Integer getCantidad() {
		return cantidad;
	}
	public void setCantidad(Integer cantidad) {
		this.cantidad = cantidad;
	}
	
	public Double getSubtotal() {
		return producto.getPrecio() * cantidad;
	}
	
}
