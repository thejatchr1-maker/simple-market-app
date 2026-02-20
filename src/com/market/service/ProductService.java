package com.market.service;

import com.market.dao.ProductDAO;
import com.market.model.Product;

public class ProductService {

    private ProductDAO productDAO = new ProductDAO();
    private int productIdCounter = 1;

    public void createProduct(String name, double price) {
        Product product = new Product(productIdCounter++, name, price);
        productDAO.save(product);
    }

    public void showAllProducts() {
        productDAO.printAllProducts();
    }
}