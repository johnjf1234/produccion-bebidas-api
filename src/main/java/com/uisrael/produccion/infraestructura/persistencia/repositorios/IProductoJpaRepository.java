package com.uisrael.produccion.infraestructura.persistencia.repositorios;

import org.springframework.data.jpa.repository.JpaRepository;

import com.uisrael.produccion.infraestructura.persistencia.jpa.ProductoJpa;

public interface IProductoJpaRepository extends JpaRepository<ProductoJpa, Integer> {
}
