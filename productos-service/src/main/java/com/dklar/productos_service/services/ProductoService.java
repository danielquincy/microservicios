package com.dklar.productos_service.services;

import com.dklar.productos_service.model.dtos.ProductoRequest;
import com.dklar.productos_service.model.dtos.ProductoResponse;
import com.dklar.productos_service.model.entities.Producto;
import com.dklar.productos_service.repositories.ProductoRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class ProductoService {

    private final ProductoRepository productoRepository;

    public List<ProductoResponse> getAll(){
        var productos = this.productoRepository.findAll();
        return productos.stream().map(this::mapToProductoResponse).toList();
    }

    public void agregarProducto(ProductoRequest productoRequest) {
        var producto = Producto.builder()
                .sku(productoRequest.getSku())
                .name(productoRequest.getName())
                .description(productoRequest.getDescription())
                .price(productoRequest.getPrice())
                .status(productoRequest.getStatus())
                .build();
        this.productoRepository.save(producto);

        log.info("Producto agregado con exito {}", producto);
    }

    private ProductoResponse mapToProductoResponse(Producto producto) {
        return ProductoResponse.builder()
                .id(producto.getId())
                .sku(producto.getSku())
                .name(producto.getName())
                .description(producto.getDescription())
                .price(producto.getPrice())
                .status(producto.getStatus())
                .build();

    }




}
