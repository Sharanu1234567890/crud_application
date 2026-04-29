package com.example.crudapi.service;

import com.example.crudapi.dto.ProductRequestDTO;
import com.example.crudapi.dto.ProductResponseDTO;

import java.math.BigDecimal;
import java.util.List;

public interface ProductService {


    
    ProductResponseDTO createProduct(ProductRequestDTO requestDTO);

    ProductResponseDTO getProductById(Long id);

    List<ProductResponseDTO> getAllProducts();

    ProductResponseDTO updateProduct(Long id, ProductRequestDTO requestDTO);

    void deleteProduct(Long id);

    List<ProductResponseDTO> getProductsByCategory(String category);

    List<ProductResponseDTO> searchProductsByName(String name);

    List<ProductResponseDTO> getProductsByPriceRange(BigDecimal minPrice, BigDecimal maxPrice);

    List<ProductResponseDTO> getLowStockProducts(int threshold);
}
