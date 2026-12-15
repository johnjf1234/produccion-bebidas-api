package com.uisrael.produccion.presentacion.dto.response;

import java.math.BigDecimal;

import lombok.Data;

@Data
public class ProductoResponseDTO {
	private Integer idProducto;
	private String nombre;
	private String presentacion;
	private BigDecimal precio;
	private boolean activo;
}
