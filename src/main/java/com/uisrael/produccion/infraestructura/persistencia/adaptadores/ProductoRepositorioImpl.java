package com.uisrael.produccion.infraestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;

import com.uisrael.produccion.dominio.entidades.Producto;
import com.uisrael.produccion.dominio.repositorios.IProductoRepositorio;
import com.uisrael.produccion.infraestructura.persistencia.mapeadores.IProductoJpaMapper;
import com.uisrael.produccion.infraestructura.persistencia.repositorios.IProductoJpaRepository;

// Adaptador: implementa el puerto del dominio usando JPA
public class ProductoRepositorioImpl implements IProductoRepositorio {
	private final IProductoJpaRepository jpaRepository;
	private final IProductoJpaMapper mapper;

	public ProductoRepositorioImpl(IProductoJpaRepository jpaRepository, IProductoJpaMapper mapper) {
		this.jpaRepository = jpaRepository;
		this.mapper = mapper;
	}

	@Override
	public Producto guardar(Producto producto) {
		return mapper.toDomain(jpaRepository.save(mapper.toEntity(producto)));
	}

	@Override
	public Optional<Producto> buscarPorId(int id) {
		return jpaRepository.findById(id).map(mapper::toDomain);
	}

	@Override
	public List<Producto> listarTodos() {
		return jpaRepository.findAll().stream().map(mapper::toDomain).toList();
	}

	@Override
	public void eliminar(int id) {
		jpaRepository.deleteById(id);
	}
}
