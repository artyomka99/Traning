package org.example;

public class Dish {
    private final String name;
    private final int price;
    private final int weightGrams;
    private final int cookingTimeMinutes;

    public Dish(String name, int price, int weightGrams, int cookingTimeMinutes) {
        this.name = name;
        this.price = price;
        this.weightGrams = weightGrams;
        this.cookingTimeMinutes = cookingTimeMinutes;
    }

    public void printInfo(){
        System.out.println(name);
        System.out.println(price);
        System.out.println(weightGrams);
        System.out.println(cookingTimeMinutes);
    }
}
