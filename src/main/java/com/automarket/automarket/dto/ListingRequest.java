package com.automarket.automarket.dto;

import java.math.BigDecimal;

public record ListingRequest(
   Long vehicleId,
   BigDecimal price,
   String description,
   Integer mileage,
   String imageUrl


) {}
