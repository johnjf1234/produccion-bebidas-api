package com.uisrael.produccion.presentacion.controladores;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import com.uisrael.produccion.aplicacion.casosuso.entradas.IProductoUseCase;
import com.uisrael.produccion.presentacion.dto.request.ProductoRequestDTO;
import com.uisrael.produccion.presentacion.dto.response.ProductoResponseDTO;
import com.uisrael.produccion.presentacion.mapeadores.IProductoDtoMapper;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/productos")
public class ProductoControlador {
	private final IProductoUseCase productoUseCase;
	private final IProductoDtoMapper mapper;

	public ProductoControlador(IProductoUseCase productoUseCase, IProductoDtoMapper mapper) {
		this.productoUseCase = productoUseCase;
		this.mapper = mapper;
	}

	@GetMapping
	public List<ProductoResponseDTO> listar() {
		return productoUseCase.listar().stream().map(mapper::toResponseDto).toList();
	}

	@GetMapping("/{id}")
	public ProductoResponseDTO obtenerPorId(@PathVariable int id) {
		return mapper.toResponseDto(productoUseCase.obtenerPorId(id));
	}

	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	public ProductoResponseDTO crear(@Valid @RequestBody ProductoRequestDTO request) {
		return mapper.toResponseDto(productoUseCase.crear(mapper.toDomain(request)));
	}

	@DeleteMapping("/{id}")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	public void eliminar(@PathVariable int id) {
		productoUseCase.eliminar(id);
	}
}
