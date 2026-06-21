package com.prakash.rest_reference.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;
import java.time.Instant;

public class ProductDtos {

    private ProductDtos() {
    }

    public record ProductResponse(
            Long id,
            String name,
            String category,
            BigDecimal price,
            boolean inStock,
            Instant createdAt
    ) {
    }

    public record CreateProductRequest(
            @NotBlank @Size(max = 120) String name,
            @NotBlank @Size(max = 60) String category,
            @NotNull @Positive BigDecimal price,
            Boolean inStock
    ) {
    }

    public record UpdateProductRequest(
            @NotBlank @Size(max = 120) String name,
            @NotBlank @Size(max = 60) String category,
            @NotNull @Positive BigDecimal price,
            @NotNull Boolean inStock
    ) {
    }
}