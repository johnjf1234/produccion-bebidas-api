package com.uisrael.produccion.presentacion.dto.request;

import java.math.BigDecimal;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ProductoRequestDTO {
	@NotBlank(message = "El nombre es obligatorio")
	private String nombre;

	@NotBlank(message = "La presentación es obligatoria")
	private String presentacion;

	@NotNull
	@DecimalMin(value = "0.0", message = "El precio no puede ser negativo")
	private BigDecimal precio;
}
