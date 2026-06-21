package com.code.objectmapper.controller;

import com.code.objectmapper.entity.Product;
import com.code.objectmapper.mapper.ProductMapper;
import com.code.objectmapper.model.ProductDto;
import com.code.objectmapper.model.ProductDtoResponse;
import com.code.objectmapper.service.DtoValidator;
import com.code.objectmapper.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tools.jackson.databind.ObjectMapper;

import java.util.List;

import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;
    private final ObjectMapper objectMapper;
    private final ProductMapper productMapper;


    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<String> getAllProducts() {
        List<Product> products = productService.getAllProducts();
        List<ProductDto> responses = products.stream()
                .map(productMapper::toModel)
                .collect(Collectors.toList());
        String json = objectMapper.writeValueAsString(responses);
        return ResponseEntity.ok().contentType(MediaType.APPLICATION_JSON).body(json);
    }

    @GetMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<String> getProduct(@PathVariable Long id) {
        Product product = productService.getProductById(id);
        ProductDto response = productMapper.toModel(product);
        String json = objectMapper.writeValueAsString(response);
        return ResponseEntity.ok().contentType(MediaType.APPLICATION_JSON).body(json);
    }

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<String> createProduct(@RequestBody String jsonBody) {
        ProductDto request = objectMapper.readValue(jsonBody, ProductDto.class);
        Product product = productMapper.toEntity(request);
        Product created = productService.createProduct(product);
        ProductDtoResponse response = productMapper.fromEntity(created);
        String json = objectMapper.writeValueAsString(response);
        return ResponseEntity.status(HttpStatus.CREATED)
                .contentType(MediaType.APPLICATION_JSON)
                .body(json);
    }

    @PutMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<String> updateProduct(@PathVariable Long id, @RequestBody String jsonBody) {
        ProductDto request = objectMapper.readValue(jsonBody, ProductDto.class);
        DtoValidator.validate(request);
        Product product = productMapper.toEntity(request);
        Product updated = productService.updateProduct(id, product);
        ProductDtoResponse response = productMapper.fromEntity(updated);
        String json = objectMapper.writeValueAsString(response);
        return ResponseEntity.ok().contentType(MediaType.APPLICATION_JSON).body(json);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);
    }
}
