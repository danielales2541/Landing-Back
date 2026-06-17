package com.automarket.automarket.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "service_orders")
public class ServiceOrder {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Relación con el vehículo que entra a reparación.
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "vehicle_id", nullable = false)
    private Vehicle vehicle;

    @Column(name = "description_damage", nullable = false, columnDefinition = "TEXT")
    private String descriptionDamage;

    @Column(name = "estimated_price")
    private BigDecimal estimatedPrice;

    // Estados: RECIBIDO, PROCESO, PINTURA, LISTO
    @Column(length = 30)
    private String status;

    @Column(name = "entry_date", updatable = false)
    private LocalDateTime entryDate;

    @Column(name = "delivery_date")
    private LocalDateTime deliveryDate;

    @PrePersist
    protected void onCreate() {
        this.entryDate = LocalDateTime.now();
        if (this.status == null) this.status = "RECIBIDO";
    }
}