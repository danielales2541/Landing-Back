package com.automarket.automarket.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "vehicles")
public class Vehicle {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Número de Identificación Vehicular (Serie)
    @Column(unique = true, length = 17)
    private String vin;

    @Column(nullable = false, length = 50)
    private String brand;

    @Column(nullable = false, length = 50)
    private String model;

    @Column(name = "year_model", nullable = false)
    private Integer yearModel;

    private String color;

    // Código de color (muy importante para el área de pintura/hojalatería)
    @Column(name = "color_code")
    private String colorCode;

    private String transmission;

    // Estado del vehículo: DISPONIBLE, EN_TALLER, VENDIDO
    @Column(columnDefinition = "VARCHAR(20) DEFAULT 'DISPONIBLE'")
    private String status;

    /**
     * RELACIÓN: Muchos vehículos pueden pertenecer a un mismo Usuario.
     * JoinColumn indica que en la tabla 'vehicles' habrá una columna 'owner_id'.
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "owner_id")
    private User owner;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
        if (this.status == null) {
            this.status = "DISPONIBLE";
        }
    }
}