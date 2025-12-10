package com.techie.microservices.product_service.service;


import com.techie.microservices.product_service.dto.ProductRequest;
import com.techie.microservices.product_service.dto.ProductResponse;
import com.techie.microservices.product_service.model.Product;
import com.techie.microservices.product_service.repository.ProductRepository;
import lombok.Builder;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
//RequiredArgsConstructor ?
public class productService {

    private final ProductRepository repository;

    public ProductResponse createProduct(ProductRequest productRequest){

        Product product= Product.builder()
                .name(productRequest.name())
                .description(productRequest.description())
                .price(productRequest.price())
                .build();

        repository.save(product);
        log.info("product created successfully");

        return new ProductResponse(product.getId(),product.getName(),product.getDescription(),product.getPrice());
    }


    public List<ProductResponse> getAllProduct() {

        return repository.findAll()
                .stream()
                .map(product -> new ProductResponse(product.getId(), product.getName(),product.getDescription(),product.getPrice()))
                .toList();

    }
}
