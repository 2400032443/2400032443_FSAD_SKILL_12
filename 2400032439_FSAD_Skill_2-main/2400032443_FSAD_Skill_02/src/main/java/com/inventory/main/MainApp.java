package com.inventory.main;

import com.inventory.dao.ProductDAO;
import com.inventory.entity.Product;

public class MainApp {

    public static void main(String[] args) {

        ProductDAO dao = new ProductDAO();

        // Insert products
        dao.addProduct(new Product("Laptop", "Gaming Laptop", 75000, 5));
        dao.addProduct(new Product("Mobile", "Android Phone", 25000, 10));
        dao.addProduct(new Product("Tablet", "Electronics", 15000, 8));
        dao.addProduct(new Product("Keyboard", "Electronics", 1200, 15));
        dao.addProduct(new Product("Mouse", "Electronics", 700, 20));
        dao.addProduct(new Product("Monitor", "Electronics", 9000, 6));
        dao.addProduct(new Product("Printer", "Electronics", 11000, 4));
        dao.addProduct(new Product("Speaker", "Electronics", 3000, 10));

        // Retrieve product
        Product p = dao.getProduct(1);
        System.out.println("Product: " + p.getName() + " Price: " + p.getPrice());

        // Update product
        dao.updateProduct(1, 70000, 7);


        System.out.println("CRUD Operations Completed");
    }
}