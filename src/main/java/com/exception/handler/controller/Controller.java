package com.exception.handler.controller;

import com.exception.handler.model.Product;
import com.exception.handler.service.Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class Controller {

    @Autowired
    Service service;

    @GetMapping(value = "/product")
    public Product getProductById(@RequestParam String productId){
        return service.findById(Integer.parseInt(productId));
    }

    @GetMapping(value = "/products")
    public List<Product> getProducts(){
        return service.getAllProducts();
    }
}
