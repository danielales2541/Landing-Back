package com.automarket.automarket.controller;


import com.automarket.automarket.dto.AuthLogin;
import com.automarket.automarket.dto.AuthResponse;
import com.automarket.automarket.dto.LoginRequest;
import com.automarket.automarket.dto.RegisterRequest;
import com.automarket.automarket.service.AuthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@Tag(name = "Auth", description ="Enpoint para autenticar usuario mediante username y password")
public class AuthCOntroller {
    private final AuthService authService;

    @Operation(summary = "login", description = "Endpoint para autenticar usuarios mediante username y password")
    @PostMapping("/login")
    public ResponseEntity<AuthLogin> login(@Valid @RequestBody LoginRequest loginRequest){
        return ResponseEntity.ok(authService.login(loginRequest));
    }

    @Operation(summary = "Registro", description = "Crea un nuevo usuario en el sistema")
    @PostMapping("register")
    public ResponseEntity<AuthResponse> REGISTER(@Valid @RequestBody RegisterRequest registerRequest){
        return ResponseEntity.ok(authService.register(registerRequest));
    }

}
