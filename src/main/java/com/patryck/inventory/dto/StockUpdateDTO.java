package com.patryck.inventory.dto;

import jakarta.validation.constraints.NotNull;

public record StockUpdateDTO(
    @NotNull(message = "Operação é obrigatória")
    StockOperation operation,

    @NotNull(message = "Quantidade é obrigatória")
    Integer quantity
) {}
