package com.formos;

import java.util.HashMap;
import java.util.Map;

/**
 * Calculates ingredient requirements for each drink flavor
 * based on the vendor's recipe.
 */
public class Recipe {

    public static final double DRINK_SIZE = 300.0;
    private static final double RATIO = DRINK_SIZE / 100.0;

    public static Map<String, Double> getRequirements(String flavor) {

        Map<String, Double> reqs = new HashMap<>();

        // Base ingredients
        reqs.put("Ice", 30.0 * RATIO);
        reqs.put("Condensed Milk", 20.0 * RATIO);
        reqs.put("Sugar", 8.0 * RATIO);

        // Blended fruit needed
        double blendedFruitNeeded = 50.0 * RATIO;

        switch (flavor.toLowerCase()) {
            case "strawberry" -> reqs.put("Strawberry", blendedFruitNeeded);
            case "banana"     -> reqs.put("Banana", blendedFruitNeeded * 1.2);
            case "mango"      -> reqs.put("Mango", blendedFruitNeeded * 1.4);
        }

        return reqs;
    }
}

