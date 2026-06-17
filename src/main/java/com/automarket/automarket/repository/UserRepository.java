package com.automarket.automarket.repository;

import com.automarket.automarket.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository  extends JpaRepository<User, Long> {

    // BUSCAMOS POR USER NAME PARA EL PROCESO DE LOGIN
    Optional<User> findByUsername(String username);

    //para validar que no se repitan correos al registrarse
    Boolean existsByEmail(String email);
}
