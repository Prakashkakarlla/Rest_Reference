package com.prakash.rest_reference.service;

import com.prakash.rest_reference.dto.ProductDtos.CreateProductRequest;
import com.prakash.rest_reference.dto.ProductDtos.UpdateProductRequest;
import com.prakash.rest_reference.entity.Product;
import com.prakash.rest_reference.exception.ResourceNotFoundException;
import com.prakash.rest_reference.repository.ProductRepository;
import com.prakash.rest_reference.spec.ProductSpecifications;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
@Transactional
public class ProductService {

    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public Page<Product> list(String category, Boolean inStock, BigDecimal maxPrice, Pageable pageable) {
        Specification<Product> spec = Specification
                .where(ProductSpecifications.hasCategory(category))
                .and(ProductSpecifications.inStock(inStock))
                .and(ProductSpecifications.priceLessThanOrEqual(maxPrice));
        return repository.findAll(spec, pageable);
    }

    @Transactional(readOnly = true)
    public Product getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product", id));
    }

    public Product create(CreateProductRequest req) {
        Product product = new Product(
                req.name(),
                req.category(),
                req.price(),
                req.inStock() == null || req.inStock()
        );
        return repository.save(product);
    }

    public Product update(Long id, UpdateProductRequest req) {
        Product product = getById(id);
        product.setName(req.name());
        product.setCategory(req.category());
        product.setPrice(req.price());
        product.setInStock(req.inStock());
        return repository.save(product);
    }

    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("Product", id);
        }
        repository.deleteById(id);
    }
}