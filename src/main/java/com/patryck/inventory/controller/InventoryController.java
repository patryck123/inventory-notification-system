package com.patryck.inventory.controller;

import com.patryck.inventory.dto.ProductRequestDTO;
import com.patryck.inventory.dto.StockUpdateDTO;
import com.patryck.inventory.entity.Product;
import com.patryck.inventory.service.InventoryService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/inventory")
@RequiredArgsConstructor
@Tag(name = "Estoque", description = "Controle de estoque com alertas automáticos")
public class InventoryController {

    private final InventoryService inventoryService;

    @PostMapping("/products")
    @Operation(summary = "Cadastrar produto")
    public ResponseEntity<Product> create(@Valid @RequestBody ProductRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(inventoryService.create(dto));
    }

    @GetMapping("/products")
    @Operation(summary = "Listar todos os produtos")
    public ResponseEntity<List<Product>> findAll() {
        return ResponseEntity.ok(inventoryService.findAll());
    }

    @GetMapping("/products/{id}")
    @Operation(summary = "Buscar produto por ID")
    public ResponseEntity<Product> findById(@PathVariable Long id) {
        return ResponseEntity.ok(inventoryService.findById(id));
    }

    @GetMapping("/products/low-stock")
    @Operation(summary = "Listar produtos com estoque abaixo do mínimo")
    public ResponseEntity<List<Product>> findLowStock() {
        return ResponseEntity.ok(inventoryService.findLowStock());
    }

    @PatchMapping("/products/{id}/stock")
    @Operation(summary = "Atualizar estoque (ADD ou REMOVE)")
    public ResponseEntity<Product> updateStock(@PathVariable Long id,
                                               @Valid @RequestBody StockUpdateDTO dto) {
        return ResponseEntity.ok(inventoryService.updateStock(id, dto));
    }
}
