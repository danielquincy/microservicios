package com.dklar.inventario_service.model.dtos;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class OrdenItemsRequest {

    private Long id;
    private String sku;
    private BigDecimal price;
    private Long cantidad;
}
