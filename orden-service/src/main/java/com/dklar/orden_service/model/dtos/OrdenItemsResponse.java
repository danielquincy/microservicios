package com.dklar.orden_service.model.dtos;

import java.math.BigDecimal;

public record OrdenItemsResponse(Long id, String sku, BigDecimal precio, Long cantidad) {
}
