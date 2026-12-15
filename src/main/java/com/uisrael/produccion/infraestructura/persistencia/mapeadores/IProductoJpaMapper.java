package com.uisrael.produccion.infraestructura.persistencia.mapeadores;

import org.mapstruct.Mapper;

import com.uisrael.produccion.dominio.entidades.Producto;
import com.uisrael.produccion.infraestructura.persistencia.jpa.ProductoJpa;

@Mapper(componentModel = "spring")
public interface IProductoJpaMapper {

	default Producto toDomain(ProductoJpa entity) {
		if (entity == null) return null;
		return Producto.reconstruir(entity.getIdProducto(), entity.getNombre(),
				entity.getPresentacion(), entity.getPrecio(), entity.isActivo());
	}

	ProductoJpa toEntity(Producto producto);
}
