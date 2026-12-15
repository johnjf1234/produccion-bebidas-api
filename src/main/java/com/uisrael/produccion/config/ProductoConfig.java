package com.uisrael.produccion.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.uisrael.produccion.aplicacion.casosuso.entradas.IProductoUseCase;
import com.uisrael.produccion.aplicacion.casosuso.impl.ProductoUseCaseImpl;
import com.uisrael.produccion.dominio.repositorios.IProductoRepositorio;
import com.uisrael.produccion.infraestructura.persistencia.adaptadores.ProductoRepositorioImpl;
import com.uisrael.produccion.infraestructura.persistencia.mapeadores.IProductoJpaMapper;
import com.uisrael.produccion.infraestructura.persistencia.repositorios.IProductoJpaRepository;

// Dominio y aplicación no conocen Spring: los beans se declaran aquí manualmente
@Configuration
public class ProductoConfig {

	@Bean
	IProductoRepositorio productoRepositorio(IProductoJpaRepository jpaRepository, IProductoJpaMapper mapper) {
		return new ProductoRepositorioImpl(jpaRepository, mapper);
	}

	@Bean
	IProductoUseCase productoUseCase(IProductoRepositorio productoRepositorio) {
		return new ProductoUseCaseImpl(productoRepositorio);
	}
}
