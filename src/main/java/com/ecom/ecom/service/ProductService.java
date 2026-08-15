package com.ecom.ecom.service;

import com.ecom.ecom.controller.ProductController;
import com.ecom.ecom.dto.ProductRequest;
import com.ecom.ecom.dto.ProductResponse;
import com.ecom.ecom.model.Product;
import com.ecom.ecom.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProductService {
    private final ProductRepository productRepository;
    public ProductResponse createProduct(ProductRequest productRequest) {
        Product product = new Product();
        updateProductFromProductRequest(product, productRequest);
        Product savedProduct = productRepository.save(product);
        return mapToProductResponse(savedProduct);
    }

    private ProductResponse mapToProductResponse(Product savedProduct) {
        ProductResponse response = new ProductResponse();
        response.setId(savedProduct.getId());
        response.setCategory(savedProduct.getCategory());
        response.setName(savedProduct.getName());
        response.setPrice(savedProduct.getPrice());
        response.setStockQuantity(savedProduct.getStockQuantity());
        response.setDescription(savedProduct.getDescription());
        response.setActive(savedProduct.getActive());
        response.setImageUrl(savedProduct.getImageUrl());
        return response;


    }

    private void updateProductFromProductRequest(Product product, ProductRequest productRequest) {
//        ProductResponse response = new ProductResponse();
        product.setCategory(productRequest.getCategory());
        product.setName(productRequest.getName());
        product.setPrice(productRequest.getPrice());
        product.setStockQuantity(productRequest.getStockQuantity());
        product.setDescription(productRequest.getDescription());
//        product.setActive(productRequest.getActive());
        product.setImageUrl(productRequest.getImageUrl());


    }
}
