package com.exception.handler.service;

import com.exception.handler.exceptions.NoProductFoundExceptions;
import com.exception.handler.model.Product;
import org.springframework.http.ResponseEntity;

import java.util.Arrays;
import java.util.List;

@org.springframework.stereotype.Service
public class Service {
    List<Product> productList = Arrays.asList(
            new Product("book",1,100),
            new Product("book",2,200),
            new Product("book",3,300),
            new Product("book",4,400),
            new Product("book",5,150),
            new Product("book",6,500)
    );
   public Product findById(int id){
       try{
           return productList.stream().filter(e -> e.getProductId() == id).findFirst().orElseThrow();
       } catch(Exception e){
           throw new NoProductFoundExceptions("No Product found");

       }
    }

    public List<Product> getAllProducts() {
    return productList;
   }
}
