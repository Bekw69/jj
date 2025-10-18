package com.example.springcrud2.service.impl;

import com.example.springcrud2.dto.ProductDto;
import com.example.springcrud2.mapper.ProductMapper;
import com.example.springcrud2.model.Product;
import com.example.springcrud2.repository.ProductRepository;
import com.example.springcrud2.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {
    private final ProductRepository productRepository;
    private final ProductMapper productMapper;


    @Override
    public List<ProductDto> getAll() {
        return productMapper.toDtoList(productRepository.findAll());
    }

    @Override
    public ProductDto getById(Long id) {
        return productMapper.toDto(productRepository.findById(id).orElse(null));
    }

    @Override
    public void addProduct(ProductDto productDto) {
        productRepository.save(productMapper.toEntity(productDto));

    }

    @Override
    public ProductDto updateById(Long id, ProductDto productDto) {
        Product product = productMapper.toEntity(productDto);
        Product updateProduct = productRepository.findById(id).orElseThrow(() -> new NoSuchElementException("Nor found"));

        updateProduct.setName(product.getName());
        return productMapper.toDto(productRepository.save(updateProduct));
    }

    @Override
    public void deleteById(Long id) {
        productRepository.deleteById(id);
    }
}
package com.example.springproject.controller;

import com.example.springproject.dto.ProductDto;
import com.example.springproject.service.impl.ProductServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/product")
@RequiredArgsConstructor
public class ProductApi {
    private final ProductServiceImpl productService;

    @GetMapping
    public ResponseEntity<?> getAll() {
        return new ResponseEntity<>(productService.getAll(), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable(name = "id") Long id) {
        return new ResponseEntity<>(productService.getById(id), HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<?> addProduct(@RequestBody ProductDto productDto) {
        productService.addProduct(productDto);
        return new ResponseEntity<>(HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateProduct(@PathVariable(name = "id") Long id, @RequestBody ProductDto productDto) {
        productService.updateProduct(id, productDto);
        return new ResponseEntity<>(HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteProduct(@PathVariable(name = "id") Long id, @RequestBody ProductDto productDto) {
        if (productService.deleteProduct(id)) {
            return new ResponseEntity<>(HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}
git init
git add .
git commit -m "first commit"
git branch -M main
git remote add origin https://github.com/Bekw69/jj.git
git push -u origin main