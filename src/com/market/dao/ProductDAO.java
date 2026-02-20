package com.market.dao;

import com.market.model.Product;

public class ProductDAO {

    private Product[] products = new Product[100];
    private int count = 0;

    public void save(Product product) {
        if (count < products.length) {
            products[count] = product;
            count++;
            System.out.println("Product added successfully!");
        } else {
            System.out.println("Product storage is full!");
        }
    }

    public void printAllProducts() {
        if (count == 0) {
            System.out.println("No products found.");
            return;
        }

        for (int i = 0; i < count; i++) {
            System.out.println(
                    products[i].getId() + " | " +
                            products[i].getName() + " | $" +
                            products[i].getPrice()
            );
        }
    }
}