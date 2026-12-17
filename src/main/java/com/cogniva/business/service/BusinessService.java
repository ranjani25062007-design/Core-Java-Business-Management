package com.cogniva.business.service;

import com.cogniva.business.exception.CustomerNotFoundException;
import com.cogniva.business.exception.ProductNotFoundException;
import com.cogniva.business.model.Customer;
import com.cogniva.business.model.Product;
import com.cogniva.business.repository.InMemoryRepository;

import java.math.BigDecimal;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class BusinessService {
    private final InMemoryRepository<Customer> customers;
    private final InMemoryRepository<Product> products;
    public BusinessService(InMemoryRepository<Customer> customers, InMemoryRepository<Product> products) {
        this.customers = customers; this.products = products;
    }
    public Customer requireCustomer(String id) throws CustomerNotFoundException {
        return customers.findById(id).orElseThrow(() -> new CustomerNotFoundException(id));
    }
    public Product requireProduct(String id) throws ProductNotFoundException {
        return products.findById(id).orElseThrow(() -> new ProductNotFoundException(id));
    }
    public List<Product> productsUnder(BigDecimal maximumPrice) {
        Predicate<Product> withinBudget = p -> p.getPrice().compareTo(maximumPrice) <= 0;
        return products.findAll().stream().filter(withinBudget)
                .sorted(Comparator.comparing(Product::getPrice)).toList();
    }
    public Map<String, List<Product>> productsGroupedByCategory() {
        return products.findAll().stream().collect(Collectors.groupingBy(Product::getCategory));
    }
    public BigDecimal inventoryValue() {
        return products.findAll().stream()
                .map(p -> p.getPrice().multiply(BigDecimal.valueOf(p.getStock())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}
