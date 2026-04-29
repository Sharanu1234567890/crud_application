package com.example.crudapi.repository;

import com.example.crudapi.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    // Derived query method
    List<Product> findByCategory(String category);

    // Derived query - find active products
    List<Product> findByActiveTrue();

    // Derived query - search by name containing (case-insensitive)
    List<Product> findByNameContainingIgnoreCase(String name);

    // Custom JPQL query - find products within a price range
    @Query("SELECT p FROM Product p WHERE p.price BETWEEN :minPrice AND :maxPrice")
    List<Product> findByPriceRange(@Param("minPrice") BigDecimal minPrice,
                                   @Param("maxPrice") BigDecimal maxPrice);

    // Custom JPQL query - find by category and active status
    @Query("SELECT p FROM Product p WHERE p.category = :category AND p.active = true")
    List<Product> findActiveByCatetory(@Param("category") String category);

    // Native SQL query example
    @Query(value = "SELECT * FROM products WHERE quantity < :threshold", nativeQuery = true)
    List<Product> findLowStockProducts(@Param("threshold") int threshold);
}
