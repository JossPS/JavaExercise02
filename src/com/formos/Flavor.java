package com.formos;

public enum Flavor {
    STRAWBERRY(100.0),
    BANANA(120.0),
    MANGO(140.0);

    private final double gramsPer100ml;

    Flavor(double grams) {
        this.gramsPer100ml = grams;
    }
    public double getGrams() {
        return gramsPer100ml;
    }
}
