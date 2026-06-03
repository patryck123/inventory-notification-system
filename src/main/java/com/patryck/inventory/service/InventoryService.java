package com.patryck.inventory.service;

import com.patryck.inventory.dto.ProductRequestDTO;
import com.patryck.inventory.dto.StockOperation;
import com.patryck.inventory.dto.StockUpdateDTO;
import com.patryck.inventory.entity.Product;
import com.patryck.inventory.exception.ProductNotFoundException;
import com.patryck.inventory.messaging.StockAlertMessage;
import com.patryck.inventory.messaging.StockAlertProducer;
import com.patryck.inventory.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class InventoryService {

    private final ProductRepository productRepository;
    private final StockAlertProducer alertProducer;

    @Transactional
    public Product create(ProductRequestDTO dto) {
        if (productRepository.existsBySku(dto.sku())) {
            throw new IllegalArgumentException("SKU já cadastrado: " + dto.sku());
        }
        Product product = Product.builder()
            .name(dto.name())
            .sku(dto.sku())
            .price(dto.price())
            .quantity(dto.quantity())
            .minimumStock(dto.minimumStock())
            .build();
        return productRepository.save(product);
    }

    @Cacheable("products")
    @Transactional(readOnly = true)
    public List<Product> findAll() {
        return productRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Product findById(Long id) {
        return productRepository.findById(id)
            .orElseThrow(() -> new ProductNotFoundException("Produto não encontrado: " + id));
    }

    @Transactional(readOnly = true)
    public List<Product> findLowStock() {
        return productRepository.findLowStockProducts();
    }

    @CacheEvict(value = "products", allEntries = true)
    @Transactional
    public Product updateStock(Long id, StockUpdateDTO dto) {
        Product product = findById(id);
        if (dto.operation() == StockOperation.ADD) {
            product.setQuantity(product.getQuantity() + dto.quantity());
        } else {
            int newQty = product.getQuantity() - dto.quantity();
            if (newQty < 0) throw new IllegalArgumentException("Estoque insuficiente");
            product.setQuantity(newQty);
        }
        Product saved = productRepository.save(product);
        if (saved.isBelowMinimumStock()) {
            alertProducer.sendAlert(new StockAlertMessage(
                saved.getId(), saved.getName(), saved.getSku(),
                saved.getQuantity(), saved.getMinimumStock()
            ));
        }
        return saved;
    }
}
