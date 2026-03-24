package com.formos;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        SmoothieShop shop = new SmoothieShop();
        Scanner scanner = new Scanner(System.in);

        System.out.println("--- Formos Street Vendor System ---");
        while (true) {
            System.out.println("1. List Inventory");
            System.out.println("2. Sell Strawberry");
            System.out.println("3. Sell Banana ");
            System.out.println("4. Sell Mango");
            System.out.println("5. Mix ");
            System.out.println("5. Exit");
            String choice = scanner.nextLine();

            switch (choice) {
                case "1" -> shop.displayInventory();
                case "2" -> shop.sellDrink("strawberry");
                case "3" -> shop.sellDrink("banana");
                case "4" -> shop.sellDrink("mango");
                case "5" -> {
                    System.out.println("Exiting application...");
                    System.exit(0);
                }
                default -> System.out.println("Invalid selection.");
            }
        }
    }
}