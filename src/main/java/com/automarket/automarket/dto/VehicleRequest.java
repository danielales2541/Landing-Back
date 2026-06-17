package com.automarket.automarket.dto;

import jakarta.validation.constraints.NotBlank;

public record VehicleRequest(
        @NotBlank
        String brand,
        @NotBlank
        String model,
        @NotBlank
        Integer yearModel,
        String vin,
        String color,
        String transmission


) {




}
