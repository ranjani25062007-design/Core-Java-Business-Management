package com.cogniva.business.model;



public final class Customer extends BusinessEntity {
    private String name;
    private String email;
    public Customer(String id, String name, String email) {
        super(id); setName(name); setEmail(email);
    }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public void setName(String name) {
        if (name == null || name.isBlank()) throw new IllegalArgumentException("name cannot be blank");
        this.name = name.trim();
    }
    public void setEmail(String email) {
        if (email == null || !email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$"))
            throw new IllegalArgumentException("invalid email");
        this.email = email.trim().toLowerCase();
    }
    @Override public String toString() { return "Customer{id='%s', name='%s', email='%s'}".formatted(getId(), name, email); }
}
