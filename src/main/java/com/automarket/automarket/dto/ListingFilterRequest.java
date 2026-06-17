package com.automarket.automarket.dto;

import java.math.BigDecimal;

public record ListingFilterRequest(
        String brand,
        String model,
        BigDecimal MIXPRICE,
        BigDecimal maxPrice,
        Integer minYear

) {}
