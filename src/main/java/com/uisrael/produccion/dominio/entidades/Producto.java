package com.uisrael.produccion.dominio.entidades;

import java.math.BigDecimal;

// Entidad de dominio: POJO puro, sin dependencias de Spring ni JPA
public class Producto {
	private final Integer idProducto;
	private final String nombre;
	private final String presentacion;
	private final BigDecimal precio;
	private final boolean activo;

	private Producto(Integer idProducto, String nombre, String presentacion, BigDecimal precio, boolean activo) {
		if (nombre == null || nombre.isBlank()) throw new IllegalArgumentException("El nombre es obligatorio");
		if (presentacion == null || presentacion.isBlank()) throw new IllegalArgumentException("La presentación es obligatoria");
		if (precio == null || precio.compareTo(BigDecimal.ZERO) < 0) throw new IllegalArgumentException("El precio no puede ser negativo");
		this.idProducto = idProducto;
		this.nombre = nombre;
		this.presentacion = presentacion;
		this.precio = precio;
		this.activo = activo;
	}

	public static Producto crearNuevo(String nombre, String presentacion, BigDecimal precio) {
		return new Producto(null, nombre, presentacion, precio, true);
	}

	public static Producto reconstruir(Integer idProducto, String nombre, String presentacion, BigDecimal precio, boolean activo) {
		return new Producto(idProducto, nombre, presentacion, precio, activo);
	}

	public Integer getIdProducto() { return idProducto; }
	public String getNombre() { return nombre; }
	public String getPresentacion() { return presentacion; }
	public BigDecimal getPrecio() { return precio; }
	public boolean isActivo() { return activo; }
}
