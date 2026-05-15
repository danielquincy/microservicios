package com.dklar.orden_service.controllers;


import com.dklar.orden_service.model.dtos.OrdenRequest;
import com.dklar.orden_service.model.dtos.OrdenResponse;
import com.dklar.orden_service.services.OrdenService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/ordenes")
@AllArgsConstructor
public class OrdenController {

    private final OrdenService ordenService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public String ordenar(@RequestBody OrdenRequest ordenRequest){
        this.ordenService.ordenar(ordenRequest);
        return "Orden creada con exito";
    }

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<OrdenResponse> getAllOrden(){
        return this.ordenService.getAllOrden();
    }



}
