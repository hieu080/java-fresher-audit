package com.audit.exam.part2_task1_api;

import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.math.BigDecimal;

@Service
public class ProductService {
    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public ProductResponse addProduct(ProductRequest request) {
        if (request.price() == null || request.price().compareTo(BigDecimal.ZERO) <= 0) {
            throw new PriceException("Price khong duoc rong hoac nho hon 0");
        }
        if (productRepository.existsBySku(request.sku())) {
            throw new RuntimeException("SKU da ton tai");
        }
        Product product = new Product();
        product.setName(request.name());
        product.setPrice(request.price());
        product.setCostPrice(request.costPrice());
        product.setActive(true);
        product.setSku(request.sku());
        Product saved = productRepository.save(product);

        return new ProductResponse(saved.getSku(),saved.getName(),saved.getPrice(),saved.getCostPrice(),saved.getStock(),saved.isActive(),saved.getCategory().getId());
    }
}
