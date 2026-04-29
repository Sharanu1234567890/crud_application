package com.example.crudapi.controller;

import com.example.crudapi.dto.ProductRequestDTO;
import com.example.crudapi.dto.ProductResponseDTO;
import com.example.crudapi.response.ApiResponse;
import com.example.crudapi.service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/v1/products")
@RequiredArgsConstructor
@Slf4j
public class ProductController {

    private final ProductService productService;

    // ===================== CREATE =====================
    // POST /api/v1/products
    @PostMapping
    public ResponseEntity<ApiResponse<ProductResponseDTO>> createProduct(
            @Valid @RequestBody ProductRequestDTO requestDTO) {

        ProductResponseDTO product = productService.createProduct(requestDTO);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ApiResponse.success("Product created successfully", product));
    }

    // ===================== READ (single) =====================
    // GET /api/v1/products/{id}
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<ProductResponseDTO>> getProductById(@PathVariable Long id) {
        ProductResponseDTO product = productService.getProductById(id);
        return ResponseEntity.ok(ApiResponse.success("Product fetched successfully", product));
    }

    // ===================== READ (all) =====================
    // GET /api/v1/products
    @GetMapping
    public ResponseEntity<ApiResponse<List<ProductResponseDTO>>> getAllProducts() {
        List<ProductResponseDTO> products = productService.getAllProducts();
        return ResponseEntity.ok(ApiResponse.success("Products fetched successfully", products));
    }

    // ===================== UPDATE =====================
    // PUT /api/v1/products/{id}
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<ProductResponseDTO>> updateProduct(
            @PathVariable Long id,
            @Valid @RequestBody ProductRequestDTO requestDTO) {

        ProductResponseDTO updated = productService.updateProduct(id, requestDTO);
        return ResponseEntity.ok(ApiResponse.success("Product updated successfully", updated));
    }

    // ===================== DELETE =====================
    // DELETE /api/v1/products/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);
        return ResponseEntity.ok(ApiResponse.success("Product deleted successfully"));
    }

    // ===================== CUSTOM ENDPOINTS =====================

    // GET /api/v1/products/category/{category}
    @GetMapping("/category/{category}")
    public ResponseEntity<ApiResponse<List<ProductResponseDTO>>> getByCategory(
            @PathVariable String category) {

        List<ProductResponseDTO> products = productService.getProductsByCategory(category);
        return ResponseEntity.ok(ApiResponse.success("Products fetched by category", products));
    }

    // GET /api/v1/products/search?name=laptop
    @GetMapping("/search")
    public ResponseEntity<ApiResponse<List<ProductResponseDTO>>> searchByName(
            @RequestParam String name) {

        List<ProductResponseDTO> products = productService.searchProductsByName(name);
        return ResponseEntity.ok(ApiResponse.success("Search results", products));
    }

    // GET /api/v1/products/price-range?minPrice=100&maxPrice=500
    @GetMapping("/price-range")
    public ResponseEntity<ApiResponse<List<ProductResponseDTO>>> getByPriceRange(
            @RequestParam BigDecimal minPrice,
            @RequestParam BigDecimal maxPrice) {

        List<ProductResponseDTO> products = productService.getProductsByPriceRange(minPrice, maxPrice);
        return ResponseEntity.ok(ApiResponse.success("Products in price range", products));
    }

    // GET /api/v1/products/low-stock?threshold=10
    @GetMapping("/low-stock")
    public ResponseEntity<ApiResponse<List<ProductResponseDTO>>> getLowStock(
            @RequestParam(defaultValue = "10") int threshold) {

        List<ProductResponseDTO> products = productService.getLowStockProducts(threshold);
        return ResponseEntity.ok(ApiResponse.success("Low stock products", products));
    }
}
