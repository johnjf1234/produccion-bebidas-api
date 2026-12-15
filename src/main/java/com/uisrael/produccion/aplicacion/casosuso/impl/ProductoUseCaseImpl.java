package com.uisrael.produccion.aplicacion.casosuso.impl;

import java.util.List;

import com.uisrael.produccion.aplicacion.casosuso.entradas.IProductoUseCase;
import com.uisrael.produccion.dominio.entidades.Producto;
import com.uisrael.produccion.dominio.repositorios.IProductoRepositorio;

// Caso de uso: depende solo del dominio (sin JPA, SQL ni HTTP)
public class ProductoUseCaseImpl implements IProductoUseCase {
	private final IProductoRepositorio repositorio;

	public ProductoUseCaseImpl(IProductoRepositorio repositorio) {
		this.repositorio = repositorio;
	}

	@Override
	public Producto crear(Producto producto) {
		return repositorio.guardar(producto);
	}

	@Override
	public Producto obtenerPorId(int id) {
		return repositorio.buscarPorId(id)
				.orElseThrow(() -> new IllegalArgumentException("Producto no encontrado: " + id));
	}

	@Override
	public List<Producto> listar() {
		return repositorio.listarTodos();
	}

	@Override
	public void eliminar(int id) {
		repositorio.eliminar(id);
	}
}
