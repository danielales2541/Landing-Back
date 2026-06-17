package com.automarket.automarket.dto;

import jakarta.validation.constraints.NotBlank;

public record LoginRequest(
     @NotBlank(message = "El usuario no puede estar vacio")
     String username,
     @NotBlank(message = "La contrasenia no puede estar vacia")
     String password

) {
}
