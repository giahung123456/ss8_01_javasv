package com.example.ss8_01.service;

import com.example.ss8_01.model.entity.Product;
import com.example.ss8_01.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.Map;

@Service
@Transactional
public class InventoryService {

    @Autowired
    private ProductRepository productRepository;

    public void stockIn(String sku, Integer quantity, String username, String role) {
        int updated = productRepository.incrementStock(sku, quantity);
        if (updated == 0) {
            throw new RuntimeException("Sản phẩm với SKU " + sku + " không tồn tại.");
        }
    }

    public void stockOut(String sku, Integer quantity, String username, String role) {

        Product product = productRepository.findBySku(sku)
                .orElseThrow(() -> new RuntimeException("Sản phẩm với SKU " + sku + " không tồn tại."));

        if (product.getQuantity() < quantity) {
            throw new RuntimeException("Xuất kho vượt quá số lượng hiện có! Hiện tại: " + product.getQuantity());
        }

        productRepository.decrementStock(sku, quantity);
    }

    @Transactional(readOnly = true)
    public Map<String, Object> inspectInventory() {

        try { Thread.sleep(150); } catch (InterruptedException e) { }

        Long totalQty = productRepository.getTotalQuantity();
        Double totalValue = productRepository.getTotalValue();

        Map<String, Object> report = new HashMap<>();
        report.put("totalQuantity", totalQty != null ? totalQty : 0);
        report.put("totalValue", totalValue != null ? totalValue : 0.0);
        return report;
    }

    public void deleteProduct(Long id, String username, String role) {
        if (!productRepository.existsById(id)) {
            throw new RuntimeException("Sản phẩm không tồn tại với ID: " + id);
        }
        productRepository.deleteById(id);
    }
}