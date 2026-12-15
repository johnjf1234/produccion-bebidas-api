package com.uisrael.produccion.presentacion.mapeadores;

import org.mapstruct.Mapper;

import com.uisrael.produccion.dominio.entidades.Producto;
import com.uisrael.produccion.presentacion.dto.request.ProductoRequestDTO;
import com.uisrael.produccion.presentacion.dto.response.ProductoResponseDTO;

@Mapper(componentModel = "spring")
public interface IProductoDtoMapper {

	default Producto toDomain(ProductoRequestDTO dto) {
		return Producto.crearNuevo(dto.getNombre(), dto.getPresentacion(), dto.getPrecio());
	}

	ProductoResponseDTO toResponseDto(Producto producto);
}
