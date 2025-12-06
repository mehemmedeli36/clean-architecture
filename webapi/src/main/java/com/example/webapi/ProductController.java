package com.example.webapi;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.application.product.command.AddProductCommand;
import com.example.application.product.usecase.AddProductUseCase;
import com.example.product.Product;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final AddProductUseCase addProductUseCase;

    public ProductController(AddProductUseCase addProductUseCase) {
        this.addProductUseCase = addProductUseCase;
    }

    @PostMapping
    public Product addProduct(@RequestBody AddProductCommand cmd) {
        return addProductUseCase.execute(cmd);
    }
}
