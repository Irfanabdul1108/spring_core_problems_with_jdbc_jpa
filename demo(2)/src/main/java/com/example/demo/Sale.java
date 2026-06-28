package com.example.demo;

import jakarta.persistence.*;

@Entity
public class Sale {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private int quantity;

    private double pricePerUnit;

    @ManyToOne
    private Product product;

    public Sale() {
    }

    public Sale(int quantity, double pricePerUnit, Product product) {
        this.quantity = quantity;
        this.pricePerUnit = pricePerUnit;
        this.product = product;
    }

    public int getId() {
        return id;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getPricePerUnit() {
        return pricePerUnit;
    }

    public Product getProduct() {
        return product;
    }

    @Override
    public String toString() {
        return "Sale [id=" + id +
                ", quantity=" + quantity +
                ", pricePerUnit=" + pricePerUnit +
                ", product=" + product.getName() + "]";
    }
}