package com.example.springcrud2.service;

import com.example.springcrud2.dto.ProductDto;

import java.util.List;

public interface ProductService {
    List<ProductDto> getAll();
    ProductDto getById(Long id);
    void addProduct(ProductDto productDto);
    ProductDto updateById(Long id, ProductDto productDto);
    void deleteById(Long id);

}
