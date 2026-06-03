package com.patryck.inventory.messaging;

import java.io.Serializable;

public record StockAlertMessage(
    Long productId,
    String productName,
    String sku,
    int currentQuantity,
    int minimumStock
) implements Serializable {}
