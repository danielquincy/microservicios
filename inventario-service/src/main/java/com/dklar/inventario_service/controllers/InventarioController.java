package com.dklar.inventario_service.controllers;

import com.dklar.inventario_service.model.dtos.BaseResponse;
import com.dklar.inventario_service.model.dtos.OrdenItemsRequest;
import com.dklar.inventario_service.services.InventarioService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/inventario")
@RequiredArgsConstructor
public class InventarioController {

    private final InventarioService inventarioService;

    @GetMapping("/{sku}")
    @ResponseStatus(HttpStatus.OK)
    public Boolean isInStock(@PathVariable("sku") String sku){
        return inventarioService.isInStock(sku);
    }


    @PostMapping("/in-stock")
    @ResponseStatus(HttpStatus.OK)
    public BaseResponse productosEnStock(@RequestBody List<OrdenItemsRequest> orderItems){
        return inventarioService.productosEnStock(orderItems);
    }
}
