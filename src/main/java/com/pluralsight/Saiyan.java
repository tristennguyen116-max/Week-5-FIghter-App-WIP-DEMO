package com.pluralsight;

// Saiyan extends Fighter, meaning it has everything Fighter has,
// plus the extra transform() method below.
public class Saiyan extends Fighter {

    public Saiyan(String name, int powerLevel, int health) {
        super(name, powerLevel, health);
    }

    public void transform() {
        int newPowerLevel = getPowerLevel() * 2;
        setPowerLevel(newPowerLevel);
        System.out.println(getName() + " transforms! New power level: " + newPowerLevel + "!");
    }
}

