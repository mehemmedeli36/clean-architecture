package com.example.application.product.usecase;

import com.example.application.product.command.AddProductCommand;
import com.example.product.Product;
import com.example.product.ProductRepository;

public class AddProductUseCase {

    private final ProductRepository productRepository;

    public AddProductUseCase(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public Product execute(AddProductCommand command) {
        Product p = new Product();
        p.setName(command.name());
        p.setPrice(command.price());
        p.setStock(command.stock());
        return productRepository.save(p);
    }
}
