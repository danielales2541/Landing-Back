package com.automarket.automarket.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.HashSet;
import java.util.Set;

/**
 * @Data: Genera automáticamente Getters, Setters, toString, equals y hashcode gracias a Lombok.
 * @Entity: Indica a Spring Boot que esta clase es una tabla de la base de datos.
 * @Table: Especifica el nombre real de la tabla en Postgres.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "users")
public class User implements UserDetails {

    // Identificador único (Primary Key) de la tabla
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Indica que es autoincremental (SERIAL en Postgres)
    private Long id;

    // Columna única para el nombre de usuario, no puede ser nula
    @Column(unique = true, nullable = false, length = 50)
    private String username;

    // La contraseña suele ser un string largo por el cifrado (BCrypt)
    @Column(nullable = false)
    private String password;

    // Email único para el registro
    @Column(unique = true, nullable = false, length = 100)
    private String email;

    // Nombre completo del usuario
    @Column(name = "full_name") // Mapea el nombre de la columna si es diferente al de la variable
    private String fullName;

    // Teléfono de contacto
    private String phone;

    /**
     * @Column(updatable = false): El campo no se puede modificar después de la creación.
     * DEFAULT CURRENT_TIMESTAMP en la BD se maneja aquí con el ciclo de vida de la entidad.
     */
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;
    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
            name = "user_roles",
            joinColumns = @JoinColumn(name = "user_id"),
            inverseJoinColumns = @JoinColumn(name = "role_id")
    )
    private Set<Role> roles = new HashSet<>();
    /**
     * Este método se ejecuta automáticamente antes de que el objeto se guarde por primera vez.
     * Sirve para asignar la fecha de creación actual.
     */
    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
    }
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        // Si no tienes roles todavía, devuelve una lista vacía para que compile:
        return java.util.List.of();
    }
    @ManyToMany
    @JoinTable(name="user_favoritos",
            joinColumns = @JoinColumn(name=" user_id"),
            inverseJoinColumns = @JoinColumn(name="listing_id")
    )
    private Set<CarListing> favoriteCars = new HashSet<>();
    @Override
    public boolean isAccountNonExpired() { return true; }

    @Override
    public boolean isAccountNonLocked() { return true; }

    @Override
    public boolean isCredentialsNonExpired() { return true; }

    @Override
    public boolean isEnabled() { return true; }
}