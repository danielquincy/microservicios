package com.dklar.productos_service.model.entities;

import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;
import java.math.BigDecimal;

@Entity
@Table(name = "productos")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Producto implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String sku;
    private String name;
    private String description;
    private BigDecimal price;
    private Boolean status;

    @Override
    public String toString() {
        return "Producto {" +
                "id=" + id +
                ", sku=" + sku +
                ", name=" + name +
                ", description=" + description +
                ", price=" + price +
                ", status=" + status + "}";
    }
}
