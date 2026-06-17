package com.automarket.automarket.dto;


//para manadar la respuesta al login

public record AuthResponse(
        String menssage,
        String token,
        String username,
        String fullName,
        String role


) {
}
