package com.dklar.orden_service.model.dtos;

import java.util.List;

public record OrdenResponse(Long id, String numeroOrden, List<OrdenItemsResponse> ordenItemsList) {
}
