package com.cogniva.business.model;

import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import static org.junit.jupiter.api.Assertions.*;

class OrderTest {
    @Test void calculatesOrderTotalAndReducesStock() {
        Customer c = new Customer("C1", "Asha", "asha@example.com");
        Product p = new Product("P1", "Pen", "Stationery", new BigDecimal("12.50"), 10);
        Order order = new Order("O1", c);
        order.addItem(p, 2);
        assertEquals(new BigDecimal("25.00"), order.getTotal());
        assertEquals(8, p.getStock());
    }
    @Test void rejectsQuantityAboveAvailableStock() {
        Customer c = new Customer("C1", "Asha", "asha@example.com");
        Product p = new Product("P1", "Pen", "Stationery", BigDecimal.ONE, 1);
        Order order = new Order("O1", c);
        assertThrows(IllegalArgumentException.class, () -> order.addItem(p, 2));
    }
}
