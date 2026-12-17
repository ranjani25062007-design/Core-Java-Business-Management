package com.cogniva.business.model;

import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import static org.junit.jupiter.api.Assertions.*;

class ProductTest {
    @Test void calculatesDiscountedPrice() {
        Product p = new Product("P1", "Mouse", "Electronics", new BigDecimal("100.00"), 5);
        assertEquals(new BigDecimal("90.00"), p.discountedPrice(new BigDecimal("10")));
    }
    @Test void rejectsNegativeStock() {
        assertThrows(IllegalArgumentException.class,
                () -> new Product("P1", "Mouse", "Electronics", BigDecimal.TEN, -1));
    }
    @Test void reducesStockWhenOrdering() {
        Product p = new Product("P1", "Mouse", "Electronics", BigDecimal.TEN, 5);
        p.reduceStock(2);
        assertEquals(3, p.getStock());
    }
}
