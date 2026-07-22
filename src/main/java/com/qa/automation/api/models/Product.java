package com.qa.automation.api.models;

import java.math.BigDecimal;

public record Product(int id, String name, BigDecimal price, String category, int stock, BigDecimal rating) {
}
