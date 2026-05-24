package com.example.ss8_01.controller;

import com.example.ss8_01.model.dto.StockRequestDTO;
import com.example.ss8_01.service.InventoryService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/products")
public class ProductController {

    @Autowired
    private InventoryService inventoryService;

    @PostMapping("/stock-in")
    public ResponseEntity<String> stockIn(
            @RequestHeader("X-User") String username,
            @RequestHeader("X-Role") String role,
            @Valid @RequestBody StockRequestDTO request) {
        inventoryService.stockIn(request.getSku(), request.getQuantity(), username, role);
        return ResponseEntity.ok("Nhập kho thành công");
    }

    @PostMapping("/stock-out")
    public ResponseEntity<String> stockOut(
            @RequestHeader("X-User") String username,
            @RequestHeader("X-Role") String role,
            @Valid @RequestBody StockRequestDTO request) {
        inventoryService.stockOut(request.getSku(), request.getQuantity(), username, role);
        return ResponseEntity.ok("Xuất kho thành công");
    }

    @GetMapping("/inspect")
    public ResponseEntity<Map<String, Object>> inspect(
            @RequestHeader("X-User") String username,
            @RequestHeader("X-Role") String role) {
        return ResponseEntity.ok(inventoryService.inspectInventory());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteProduct(
            @PathVariable Long id,
            @RequestHeader("X-User") String username,
            @RequestHeader("X-Role") String role) {
        inventoryService.deleteProduct(id, username, role);
        return ResponseEntity.ok("Xóa sản phẩm thành công");
    }
}


