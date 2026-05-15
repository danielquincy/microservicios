package com.dklar.orden_service.services;

import com.dklar.orden_service.model.dtos.*;
import com.dklar.orden_service.model.entities.Orden;
import com.dklar.orden_service.model.entities.OrdenItems;
import com.dklar.orden_service.repositories.OrdenRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class OrdenService {

    private final OrdenRepository ordenRepository;
    private final WebClient.Builder webClientBuilder;

    public void ordenar(OrdenRequest ordenRequest) {

        //verificar stock en Microservicio de Inventario
        BaseResponse result = this.webClientBuilder.build()
                .post()
                .uri("http://localhost:8081/api/inventario/in-stock")
                .bodyValue(ordenRequest.getOrdenItems())
                .retrieve()
                .bodyToMono(BaseResponse.class)
                .block();

        if (result != null && !result.hasErrors()) {
            Orden orden = new Orden();
            orden.setNumeroOrden(UUID.randomUUID().toString());
            orden.setOrdenItemsList(ordenRequest.getOrdenItems()
                    .stream()
                    .map(ordenItemsRequest -> mapearOrdenItemRequestToOrdenItem(ordenItemsRequest, orden))
                    .toList());
            this.ordenRepository.save(orden);
        } else {
            throw new IllegalArgumentException("Algunos de los productos no están en stock");
        }


    }

    private OrdenItems mapearOrdenItemRequestToOrdenItem(OrdenItemsRequest ordenItemsRequest, Orden orden) {
        return OrdenItems.builder()
                .id(ordenItemsRequest.getId())
                .sku(ordenItemsRequest.getSku())
                .precio(ordenItemsRequest.getPrecio())
                .cantidad(ordenItemsRequest.getCantidad())
                .orden(orden)
                .build();
    }

    public List<OrdenResponse> getAllOrden() {
        List<Orden> ordenes = this.ordenRepository.findAll();
        return ordenes.stream()
                .map(this::mapToOrdenResponse)
                .toList();
    }

    private OrdenResponse mapToOrdenResponse(Orden orden) {
        return new OrdenResponse(
                orden.getId(),
                orden.getNumeroOrden(),
                orden.getOrdenItemsList().stream()
                        .map(this::mapToOrdenItemsResponse)
                        .toList()
        );
    }

    private OrdenItemsResponse mapToOrdenItemsResponse(OrdenItems ordenItems) {
        return new OrdenItemsResponse(
                ordenItems.getId(),
                ordenItems.getSku(),
                ordenItems.getPrecio(),
                ordenItems.getCantidad()
        );
    }


}
