package com.turkcell.service;

import com.turkcell.entity.Product;
import com.turkcell.repository.IRepository;

import java.util.List;

public class ProductService {

    IRepository<Product> productRepository;
    public ProductService(IRepository<Product> productRepository){
        this.productRepository = productRepository;
    }

    public void addProduct(Product product){
        productRepository.save(product);
    }

    public List<Product> getAllProducts(){
        return productRepository.getAll();

    }

    public Product getProductById(int id){
        return productRepository.getById(id);
    }


    public boolean checkStock(int productId, int quantity){
        Product product = productRepository.getById(productId);

        if (product == null){
            return false;
        }
        else return quantity <= product.getStock();
    }

}