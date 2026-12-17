package com.cogniva.business;

import com.cogniva.business.model.*;
import com.cogniva.business.repository.InMemoryRepository;
import com.cogniva.business.service.BusinessService;
import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) {
        var customers = new InMemoryRepository<Customer>();
        var products = new InMemoryRepository<Product>();
        customers.save(new Customer("C001", "Asha Kumar", "asha@example.com"));
        products.save(new Product("P001", "Keyboard", "Electronics", new BigDecimal("1499.00"), 10));
        products.save(new Product("P002", "Notebook", "Stationery", new BigDecimal("80.00"), 50));

        var service = new BusinessService(customers, products);
        System.out.println("Customers: " + customers.findAll().size());
        System.out.println("Products under 500: " + service.productsUnder(new BigDecimal("500")));
        System.out.println("Inventory value: " + service.inventoryValue());

        var order = new Order("O001", customers.findById("C001").orElseThrow());
        order.addItem(products.findById("P002").orElseThrow(), 3);
        System.out.println("Order total: " + order.getTotal());
    }
}
