package com.dklar.orden_service.model.entities;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "ordenes")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Orden {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String numeroOrden;

    @OneToMany(mappedBy = "orden", cascade = CascadeType.ALL)
    private List<OrdenItems> ordenItemsList;

}
