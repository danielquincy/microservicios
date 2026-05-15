package com.dklar.inventario_service.services;

import com.dklar.inventario_service.model.dtos.BaseResponse;
import com.dklar.inventario_service.model.dtos.OrdenItemsRequest;
import com.dklar.inventario_service.model.entities.Inventario;
import com.dklar.inventario_service.repository.InventarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class InventarioService {

    private final InventarioRepository inventarioRepository;


    public Boolean isInStock(String sku) {
        var inventario = inventarioRepository.findBySku(sku);
        return inventario.filter(value -> value.getCantidad() > 0).isPresent();
    }

    public BaseResponse productosEnStock(List<OrdenItemsRequest> orderItems) {
        var errorList = new ArrayList<String>();
        List<String> skus = orderItems.stream().map(OrdenItemsRequest::getSku).toList();
        List<Inventario> listaInventario = inventarioRepository.findBySkuIn(skus);

        orderItems.forEach(ordenItem -> {
                    var inventario = listaInventario.stream().filter(value -> value.getSku().equals(ordenItem.getSku())).findFirst();
                    if (inventario.isEmpty()) {
                        errorList.add("El Producto con sku " + ordenItem.getSku() + " no existe!");
                    } else if (inventario.get().getCantidad() > ordenItem.getCantidad()) {
                        errorList.add("El Producto con sku " + ordenItem.getSku() + " no tiene suficiente cantidad! ");
                    }
                }

        );
        return !errorList.isEmpty() ? new BaseResponse(errorList.toArray(new String[0])) : new BaseResponse(null);
    }
}
