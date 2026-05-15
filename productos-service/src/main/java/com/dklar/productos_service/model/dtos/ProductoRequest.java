package com.dklar.productos_service.model.dtos;

import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductoRequest {

    private Long id;
    private String sku;
    private String name;
    private String description;
    private BigDecimal price;
    private Boolean status;
}
