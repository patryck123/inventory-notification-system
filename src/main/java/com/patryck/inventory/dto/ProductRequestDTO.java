package com.patryck.inventory.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

public record ProductRequestDTO(
    @NotBlank(message = "Nome é obrigatório")
    String name,

    @NotBlank(message = "SKU é obrigatório")
    String sku,

    @NotNull @Positive(message = "Preço deve ser positivo")
    BigDecimal price,

    @Min(value = 0, message = "Quantidade não pode ser negativa")
    int quantity,

    @Min(value = 1, message = "Estoque mínimo deve ser pelo menos 1")
    int minimumStock
) {}
