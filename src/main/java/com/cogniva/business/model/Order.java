package com.cogniva.business.model;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class Order extends BusinessEntity {
    private final Customer customer;
    private final List<OrderItem> items = new ArrayList<>();
    public Order(String id, Customer customer) {
        super(id);
        if (customer == null) throw new IllegalArgumentException("customer is required");
        this.customer = customer;
    }
    public Customer getCustomer() { return customer; }
    public List<OrderItem> getItems() { return Collections.unmodifiableList(items); }
    public void addItem(Product product, int quantity) {
        if (product == null) throw new IllegalArgumentException("product is required");
        if (quantity <= 0) throw new IllegalArgumentException("quantity must be positive");
        if (quantity > product.getStock()) throw new IllegalArgumentException("insufficient stock");
        product.reduceStock(quantity);
        items.add(new OrderItem(product.getId(), product.getName(), product.getPrice(), quantity));
    }
    public BigDecimal getTotal() {
        return items.stream().map(OrderItem::lineTotal).reduce(BigDecimal.ZERO, BigDecimal::add);
    }
    public record OrderItem(String productId, String productName, BigDecimal unitPrice, int quantity) {
        public OrderItem {
            if (productId == null || productId.isBlank() || productName == null || productName.isBlank())
                throw new IllegalArgumentException("product details are required");
            if (unitPrice == null || unitPrice.signum() < 0 || quantity <= 0)
                throw new IllegalArgumentException("invalid order item");
        }
        public BigDecimal lineTotal() { return unitPrice.multiply(BigDecimal.valueOf(quantity)); }
    }
}
