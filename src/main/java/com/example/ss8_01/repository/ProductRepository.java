package com.example.ss8_01.repository;

import com.example.ss8_01.model.entity.InventoryLog;
import com.example.ss8_01.model.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    Optional<Product> findBySku(String sku);

    @Modifying
    @Query("UPDATE Product p SET p.quantity = p.quantity + :quantity WHERE p.sku = :sku")
    int incrementStock(@Param("sku") String sku, @Param("quantity") Integer quantity);

    @Modifying
    @Query("UPDATE Product p SET p.quantity = p.quantity - :quantity WHERE p.sku = :sku AND p.quantity >= :quantity")
    int decrementStock(@Param("sku") String sku, @Param("quantity") Integer quantity);

    @Query("SELECT SUM(p.quantity) FROM Product p")
    Long getTotalQuantity();

    @Query("SELECT SUM(p.quantity * p.price) FROM Product p")
    Double getTotalValue();
}
