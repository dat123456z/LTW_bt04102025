package com.example.demo.service;

import java.util.List;

import com.example.demo.entity.Product;

public interface ProductServices {
	void delete(Long id);                 // Xóa theo id
    Product get(Long id);                 // Lấy 1 sản phẩm
    Product save(Product product);        // Thêm/sửa
    List<Product> listAll();              // Lấy tất cả
}
