package com.dklar.productos_service.controllers;

import com.dklar.productos_service.model.dtos.ProductoRequest;
import com.dklar.productos_service.model.dtos.ProductoResponse;
import com.dklar.productos_service.services.ProductoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/productos")
@RequiredArgsConstructor
public class ProductoController {

    private final ProductoService productoService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public void addProduct(@RequestBody ProductoRequest productoRequest) {
        this.productoService.agregarProducto(productoRequest);
    }

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<ProductoResponse> getAllProducts() {
      return   this.productoService.getAll();
    }
}
