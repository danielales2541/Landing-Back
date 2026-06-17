package com.automarket.automarket.entity;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "roles")
public class Role {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Nombre del rol: ROLE_ADMIN, ROLE_USER, ROLE_MECHANIC
    @Column(unique = true, nullable = false, length = 20)
    private String name;
}