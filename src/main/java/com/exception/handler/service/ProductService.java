package com.exception.handler.service;

import com.exception.handler.model.Product;

import java.util.List;

public interface ProductService {

    Product findByProductId();
    List<Product> getAllProduct();
    void deleteAllProduct();
    void deleteById();

}
