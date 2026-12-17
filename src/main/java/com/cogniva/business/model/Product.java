package com.cogniva.business.model;

import java.math.BigDecimal;
import java.math.RoundingMode;

public final class Product extends BusinessEntity implements Discountable {
    private final String name;
    private final String category;
    private final BigDecimal price;
    private int stock;
    public Product(String id, String name, String category, BigDecimal price, int stock) {
        super(id);
        if (name == null || name.isBlank()) throw new IllegalArgumentException("name cannot be blank");
        if (category == null || category.isBlank()) throw new IllegalArgumentException("category cannot be blank");
        if (price == null || price.signum() < 0) throw new IllegalArgumentException("price must be non-negative");
        if (stock < 0) throw new IllegalArgumentException("stock cannot be negative");
        this.name = name.trim(); this.category = category.trim();
        this.price = price.setScale(2, RoundingMode.HALF_UP); this.stock = stock;
    }
    public String getName() { return name; }
    public String getCategory() { return category; }
    public BigDecimal getPrice() { return price; }
    public int getStock() { return stock; }
    public void restock(int quantity) {
        if (quantity <= 0) throw new IllegalArgumentException("restock quantity must be positive");
        stock = Math.addExact(stock, quantity);
    }
    public void reduceStock(int quantity) {
        if (quantity <= 0) throw new IllegalArgumentException("quantity must be positive");
        if (quantity > stock) throw new IllegalArgumentException("insufficient stock");
        stock -= quantity;
    }
    @Override public BigDecimal discountedPrice(BigDecimal percentage) {
        if (percentage == null || percentage.signum() < 0 || percentage.compareTo(new BigDecimal("100")) > 0)
            throw new IllegalArgumentException("discount must be between 0 and 100");
        return price.multiply(BigDecimal.ONE.subtract(percentage.movePointLeft(2))).setScale(2, RoundingMode.HALF_UP);
    }
    @Override public String toString() { return "%s (%s) - %s, stock=%d".formatted(name, getId(), price, stock); }
}
