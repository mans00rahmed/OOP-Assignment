package com.bankapp.model;

// Custom Immutable Type
public final class Customer {

    private final String name;
    private final String id;

    // Constructor (no setters → immutable)
    public Customer(String name, String id) {
        this.name = name;
        this.id = id;
    }

    // Getter methods (immutable)
    public String name() {
        return name;
    }

    public String id() {
        return id;
    }

    @Override
    public String toString() {
        return name + " (ID: " + id + ")";
    }
}
