package com.dklar.orden_service.model.entities;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Table()
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class OrdenItems {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String sku;
    private BigDecimal precio;
    private Long cantidad;

    @ManyToOne
    @JoinColumn(name = "order_id")
    private Orden orden;
}
