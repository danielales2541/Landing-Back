package com.automarket.automarket.service.serviceImpl;

import com.automarket.automarket.config.JwtService;
import com.automarket.automarket.dto.AuthLogin;
import com.automarket.automarket.dto.AuthResponse;
import com.automarket.automarket.dto.LoginRequest;
import com.automarket.automarket.dto.RegisterRequest;
import com.automarket.automarket.entity.User;
import com.automarket.automarket.repository.UserRepository;
import com.automarket.automarket.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final JwtService jwtService;
    private final PasswordEncoder passwordEncoder;
    @Override
    public AuthLogin login(LoginRequest loginRequest){
        // 1. Buscamos al usuario por el método que acabamos de corregir
        User user = userRepository.findByUsername(loginRequest.username())
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        // 2. Validamos la contraseña (OJO: Por ahora texto plano, luego meteremos BCrypt)
        if (!passwordEncoder.matches(loginRequest.password(), user.getPassword())) {
            throw new RuntimeException("Contraseña incorrecta");
        }
        String token = jwtService.generateToken(user);

        // 3. Obtenemos el nombre del rol (si tiene roles)


        // 4. Devolvemos el DTO con la info necesaria
        return new AuthLogin(
                "Login Exitoso",
                token

        );
    }

    @Override
    public AuthResponse register(RegisterRequest registerRequest){
        if (userRepository.findByUsername(registerRequest.username()).isPresent()){
            throw new  RuntimeException("El nombre usuario ya existe en uso");
        }

        if (userRepository.existsByEmail(registerRequest.email())){
            throw new RuntimeException("El email ya esta registrado");
        }
        //crear una nnueva entidad
        User user = new User();
        user.setUsername(registerRequest.username());
        user.setEmail(registerRequest.email());
        user.setFullName(registerRequest.username());
        user.setPhone(registerRequest.phone());

        user.setPassword(passwordEncoder.encode(registerRequest.password()));
        userRepository.save(user);
        String token = jwtService.generateToken(user);
        return new AuthResponse(
                "Usuario registrado exitosamente",
                token,
                user.getUsername(),
                user.getFullName(),
                "Usser"
        );
    }


}
