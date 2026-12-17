package com.cogniva.business.exception;

public class CustomerNotFoundException extends Exception {
    public CustomerNotFoundException(String customerId) { super("Customer not found: " + customerId); }
}
