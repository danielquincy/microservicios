package com.dklar.inventario_service.utils;

import com.dklar.inventario_service.model.entities.Inventario;
import com.dklar.inventario_service.repository.InventarioRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
@Slf4j
public class DataLoader implements CommandLineRunner {

    private final InventarioRepository inventarioRepository;

    @Override
    public void run(String... args) throws Exception {
        log.info("Cargando Datos...");
        if (inventarioRepository.findAll().isEmpty()){
            inventarioRepository.saveAll(
                    List.of(
                            Inventario.builder().sku("0001").cantidad(10L).build(),
                            Inventario.builder().sku("0002").cantidad(20L).build(),
                            Inventario.builder().sku("0003").cantidad(30L).build(),
                            Inventario.builder().sku("0004").cantidad(40L).build(),
                            Inventario.builder().sku("0005").cantidad(50L).build()
                    )
            );
        }
        log.info("Datos cargados satisfactoriamente. ");
    }
}
