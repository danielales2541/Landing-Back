package com.automarket.automarket.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Set;

@Data
@Entity
@Table(name = "car_listings")
public class CarListing {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Relación 1 a 1: Una publicación pertenece a un solo vehículo
    @OneToOne
    @JoinColumn(name = "vehicle_id", nullable = false)
    private Vehicle vehicle;

    @Column(nullable = false)
    private BigDecimal price;
    private String imageUrl;
    private Integer mileage; // Kilometraje al momento de publicar

    @Column(columnDefinition = "TEXT")
    private String description;
    @ManyToMany(mappedBy = "favoriteCars")
    private Set<User> favoritedBy = new HashSet<>();
    @Column(name = "is_active")
    private Boolean isActive = true;
}