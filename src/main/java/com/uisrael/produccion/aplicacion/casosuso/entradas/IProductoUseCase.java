package com.uisrael.produccion.aplicacion.casosuso.entradas;

import java.util.List;

import com.uisrael.produccion.dominio.entidades.Producto;

public interface IProductoUseCase {
	Producto crear(Producto producto);
	Producto obtenerPorId(int id);
	List<Producto> listar();
	void eliminar(int id);
}
