package com.formos;

public class Ingredient {
    private String name;
    private double quantity;
    private String unit;

    public Ingredient(String name, double quantity, String unit) {
        this.name = name;
        this.quantity = quantity;
        this.unit = unit;
    }

    public String getName() {
        return name;
    }

    public double getQuantity() {
        return quantity;
    }

    public boolean hasEnough(double amount) {
        return quantity >= amount;
    }

    public void consume(double amount) {
        if (hasEnough(amount)) {
            quantity -= amount;
        }
    }

    @Override
    public String toString() {
        return String.format("%-15s: %.2f %s", name, quantity, unit);
    }

}
