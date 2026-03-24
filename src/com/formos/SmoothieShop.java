package com.formos;

import java.util.LinkedHashMap;
import java.util.Map;

public class SmoothieShop {
    private Map<String, Ingredient> inventory = new LinkedHashMap<>();

    public SmoothieShop() {
        inventory.put("Strawberry", new Ingredient("Strawberry", 1000, "g"));
        inventory.put("Banana", new Ingredient("Banana", 1000, "g"));
        inventory.put("Mango", new Ingredient("Mango", 1000, "g"));
        inventory.put("Ice", new Ingredient("Ice", 2000, "ml"));
        inventory.put("Condensed Milk", new Ingredient("Condensed Milk", 1000, "ml"));
        inventory.put("Sugar", new Ingredient("Sugar", 500, "g"));
    }

    public void displayInventory() {
        System.out.println("\n--- Current Inventory ---");
        for (Ingredient ingredient : inventory.values()) {
            System.out.print(ingredient);

            // Check if this specific ingredient is low for ANY flavor
            if (isStockLow(ingredient)) {
                System.out.print(" !! LOW STOCK WARNING!!");
            }
            System.out.println();
        }
    }

    private boolean isStockLow(Ingredient ingredient) {
        String flavorToCheck = ingredient.getName().toLowerCase();
        if (!flavorToCheck.equals("ice") && !flavorToCheck.equals("sugar") && !flavorToCheck.equals("condensed milk")) {
            Map<String, Double> reqs = Recipe.getRequirements(flavorToCheck);
            return ingredient.getQuantity() < (reqs.get(ingredient.getName()) * 4);
        } else {
            Map<String, Double> reqs = Recipe.getRequirements("strawberry");
            return ingredient.getQuantity() < (reqs.get(ingredient.getName()) * 4);
        }
    }

    public void sellDrink(String flavor) {
        Map<String, Double> requirements = Recipe.getRequirements(flavor);

        // Check if we have enough of everything
        for (Map.Entry<String, Double> entry : requirements.entrySet()) {
            if (!inventory.get(entry.getKey()).hasEnough(entry.getValue())) {
                System.out.println("Error: Insufficient " + entry.getKey() + " to make " + flavor + " drink.");
                return;
            }
        }

        // Consume ingredients
        requirements.forEach((name, amount) -> inventory.get(name).consume(amount));
        System.out.println("Success! Sold one 300ml " + flavor + " drink.");
    }
}
