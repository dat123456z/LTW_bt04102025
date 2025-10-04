package com.example.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.entity.Product;
import com.example.demo.repository.ProductRepository;
import com.example.demo.service.ProductServices;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductServices {

    private final ProductRepository repo;   // tiêm qua constructor

    @Override
    public List<Product> listAll() {
        return repo.findAll();
    }

    @Override
    public Product save(Product product) {
        return repo.save(product);
    }

    @Override
    public Product get(Long id) {
        // .get() như slide cũng được; dùng orElseThrow an toàn hơn
        return repo.findById(id)
                   .orElseThrow(() -> new EntityNotFoundException("Product not found: " + id));
    }

    @Override
    public void delete(Long id) {
        repo.deleteById(id);
    }
}
