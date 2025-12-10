package com.techie.microservices.product_service.controller;


import com.techie.microservices.product_service.dto.ProductRequest;
import com.techie.microservices.product_service.dto.ProductResponse;
import com.techie.microservices.product_service.model.Product;
import com.techie.microservices.product_service.service.productService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/product")
@RequiredArgsConstructor
public class ProductController {

    @Autowired
    private final productService pservice;

    @PostMapping
    @ResponseStatus(HttpStatus.ACCEPTED)
    public ProductResponse createProduct(@RequestBody ProductRequest productRequest){
        return pservice.createProduct(productRequest);
    }

    @GetMapping
    public List<ProductResponse> getAllProducts(){
        return pservice.getAllProduct();
    }

}
