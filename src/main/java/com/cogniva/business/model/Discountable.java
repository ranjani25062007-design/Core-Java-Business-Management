package com.cogniva.business.model;

import java.math.BigDecimal;

public interface Discountable {
    BigDecimal discountedPrice(BigDecimal percentage);
}
