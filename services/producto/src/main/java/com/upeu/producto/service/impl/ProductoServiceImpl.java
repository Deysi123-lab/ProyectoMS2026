package com.upeu.producto.service.impl;

import com.upeu.producto.dto.ProductoRequest;
import com.upeu.producto.dto.ProductoResponse;
import com.upeu.producto.mapper.ProductoMapper;
import com.upeu.producto.repository.ProductoRepository;
import com.upeu.producto.service.ProductoService;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProductoServiceImpl implements ProductoService {

	private final ProductoRepository productoRepository;

	@Override
	public List<ProductoResponse> findAll() {
		return productoRepository.findAll().stream()
				.map(ProductoMapper::toResponse)
				.toList();
	}

	@Override
	public ProductoResponse create(ProductoRequest request) {
		var entity = ProductoMapper.toEntity(request);
		var saved = productoRepository.save(entity);
		return ProductoMapper.toResponse(saved);
	}
}

