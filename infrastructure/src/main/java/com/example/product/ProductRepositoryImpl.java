package com.example.product;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Component;

@Component
public class ProductRepositoryImpl implements ProductRepository {

    private final ProductJpaRepository jpa;

    public ProductRepositoryImpl(ProductJpaRepository jpa) {
        this.jpa = jpa;
    }

    @Override
    public Optional<Product> findById(Long id) {
        return jpa.findById(id).map(this::toDomain);
    }

    @Override
    public List<Product> findAll() {
        return jpa.findAll().stream().map(this::toDomain).toList();
    }

    @Override
    public Product save(Product product) {
        ProductEntity e = toEntity(product);
        return toDomain(jpa.save(e));
    }

    private Product toDomain(ProductEntity e) {
        Product p = new Product();
        p.setId(e.getId());
        p.setName(e.getName());
        p.setPrice(e.getPrice());
        p.setStock(e.getStock());
        return p;
    }

    private ProductEntity toEntity(Product p) {
        ProductEntity e = new ProductEntity();
        e.setId(p.getId());
        e.setName(p.getName());
        e.setPrice(p.getPrice());
        e.setStock(p.getStock());
        return e;
    }
}
