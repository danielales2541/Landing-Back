package com.automarket.automarket.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record RegisterRequest(
        @NotBlank(message = "El usuario es obligatorio")
        @Size(min = 4, max = 20)
        String username,

        @NotBlank(message = "La contrasenia es obligatoria")
        @Size(min = 6)
        String password,

        @NotBlank(message = "el email es obligatorio")
        @Email(message = "formato invalido")
        String email,
        @NotBlank(message = "El nombre no puede estar vacio")
        String phone


) {



}
