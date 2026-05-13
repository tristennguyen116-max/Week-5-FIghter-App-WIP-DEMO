package com.pluralsight;

public class Namekian extends Fighter {

    // Namekian extends Fighter, just like Saiyan does.
    // It has its own special method: regenerate().

    public Namekian(String name, int powerLevel, int health) {
        super(name, powerLevel, health);
    }

    public void regenerate() {
        int healAmount = 30;
        int newHealth = getHealth() + healAmount;
        setHealth(newHealth);
        System.out.println(getName() + " regenerates! Health restored to: " + newHealth);
    }
}