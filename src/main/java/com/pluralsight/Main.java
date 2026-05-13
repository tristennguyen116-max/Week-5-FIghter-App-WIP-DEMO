
package com.pluralsight;

import java.util.ArrayList;
import java.util.Scanner;
import java.io.FileWriter;
import java.io.IOException;

    public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Team of fighters using ArrayList
        ArrayList<Fighter> team = new ArrayList<>();

        System.out.println("=== DBZ Battle Arena ===");
        System.out.println();

        // TODO 1: Create a Saiyan object called goku
        Saiyan goku = new Saiyan("Goku", 9000, 100);

        // TODO 2: Create a Fighter object called frieza
        Fighter frieza = new Fighter("Frieza", 8500, 100);

        // TODO 3: Let Goku attack
        goku.attack();
        // Play sound when Goku attacks
        SoundPlayer.playSound("sounds/goku-kamehameha-sound-effect.wav");

        // TODO 4: Let Frieza take damage
        frieza.takeDamage(20);

        // TODO 5: Let Goku transform
        goku.transform();

        // TODO 6: Let Goku attack again after transforming
        goku.attack();

        // TODO 7: Let Frieza take more damage
        frieza.takeDamage(50);

        // TODO 8: Let Frieza attack
        frieza.attack();

        // TODO 9: Let Goku take damage
        goku.takeDamage(30);

        // TODO 10: Add one extra Saiyan of your own
        Saiyan vegeta = new Saiyan("Vegeta", 8800, 100);
        vegeta.attack();
        vegeta.transform();

        // TODO 11: Create a Namekian and add pre-made fighters to the team
        Namekian piccolo = new Namekian("Piccolo", 7000, 100);

        // Add the pre-made fighters to the team
        team.add(goku);
        team.add(vegeta);
        team.add(piccolo);

        // Reset Frieza to full health before the interactive battle
        frieza = new Fighter("Frieza", 8500, 100);

        System.out.println();

        // Menu loop — keeps running until the user exits
        boolean running = true;

        while (running) {
            System.out.println("=== DBZ Battle Arena ===");
            System.out.println("1) Create Saiyan");
            System.out.println("2) Create Namekian");
            System.out.println("3) View Team");
            System.out.println("4) Calculate Total Team Power");
            System.out.println("5) Start Battle");
            System.out.println("6) Save Battle Report");
            System.out.println("0) Exit");
            System.out.print("Enter your choice: ");

            String choice = scanner.nextLine().trim();
            System.out.println();

            switch (choice) {

                case "1" -> {
                    // Create a Saiyan and add to team
                    System.out.print("Enter Saiyan name: ");
                    String saiyanName = scanner.nextLine().trim();

                    System.out.print("Enter power level: ");
                    int saiyanPower = Integer.parseInt(scanner.nextLine().trim());

                    System.out.print("Enter health: ");
                    int saiyanHealth = Integer.parseInt(scanner.nextLine().trim());

                    Saiyan newSaiyan = new Saiyan(saiyanName, saiyanPower, saiyanHealth);
                    team.add(newSaiyan);

                    System.out.println(saiyanName + " has been added to your team!");
                    System.out.println();

                    // Play sound when a Saiyan is created
                    try {
                        SoundPlayer.playSound("sounds/goku-kamehameha-sound-effect.wav");
                        Thread.sleep(3000);
                    } catch (InterruptedException e) {
                        System.out.println("Sound interrupted.");
                    }
                }

                case "2" -> {
                    // Create a Namekian and add to team
                    System.out.print("Enter Namekian name: ");
                    String namekianName = scanner.nextLine().trim();

                    System.out.print("Enter power level: ");
                    int namekianPower = Integer.parseInt(scanner.nextLine().trim());

                    System.out.print("Enter health: ");
                    int namekianHealth = Integer.parseInt(scanner.nextLine().trim());

                    Namekian newNamekian = new Namekian(namekianName, namekianPower, namekianHealth);
                    team.add(newNamekian);

                    System.out.println(namekianName + " has been added to your team!");
                    System.out.println();

                    // Play sound when a Namekian is created
                    try {
                        SoundPlayer.playSound("sounds/piccolo-special-beam-cannon.wav");
                        Thread.sleep(3000);
                    } catch (InterruptedException e) {
                        System.out.println("Sound interrupted.");
                    }
                }

                case "3" -> {
                    // View all fighters in the team
                    if (team.isEmpty()) {
                        System.out.println("Your team is empty. Add some fighters first!");
                    } else {
                        System.out.println("=== Your Team ===");

                        for (int i = 0; i < team.size(); i++) {
                            Fighter fighter = team.get(i);
                            String type = (fighter instanceof Saiyan) ? "Saiyan" : "Namekian";
                            System.out.println((i + 1) + ". " + fighter.getName()
                                    + " | Type: " + type
                                    + " | Power: " + fighter.getPowerLevel()
                                    + " | Health: " + fighter.getHealth());
                        }
                    }
                    System.out.println();
                }

                case "4" -> {
                    // Calculate total team power
                    if (team.isEmpty()) {
                        System.out.println("Your team is empty. Add some fighters first!");
                    } else {
                        int totalPower = 0;

                        for (Fighter fighter : team) {
                            totalPower += fighter.getPowerLevel();
                        }

                        System.out.println("=== Total Team Power ===");
                        System.out.println("Combined power level: " + totalPower);
                    }
                    System.out.println();
                }

                case "5" -> {
                    // Start the interactive battle
                    if (team.isEmpty()) {
                        System.out.println("Your team is empty. Add some fighters first!");
                        System.out.println();
                        break;
                    }

                    // Reset Frieza to full health for each battle
                    Fighter enemy = new Fighter("Frieza", 8500, 100);

                    System.out.println("=== Battle Start ===");
                    System.out.println("Your team vs Frieza!");
                    System.out.println();

                    // Play battle start sound
                    try {
                        SoundPlayer.playSound("sounds/dbz-battle-start.wav");
                        Thread.sleep(3000);
                    } catch (InterruptedException e) {
                        System.out.println("Sound interrupted.");
                    }

                    // Ask user to pick a fighter
                    System.out.println("Choose your fighter:");

                    for (int i = 0; i < team.size(); i++) {
                        Fighter fighter = team.get(i);
                        String type = (fighter instanceof Saiyan) ? "Saiyan" : "Namekian";
                        System.out.println((i + 1) + ". " + fighter.getName() + " (" + type + ")");
                    }

                    System.out.print("Enter number: ");
                    int fighterIndex = Integer.parseInt(scanner.nextLine().trim()) - 1;

                    // Default to first fighter if invalid
                    if (fighterIndex < 0 || fighterIndex >= team.size()) {
                        fighterIndex = 0;
                    }

                    Fighter player = team.get(fighterIndex);

                    // Reset player health for the battle
                    player.setHealth(100);

                    System.out.println();
                    System.out.println("You chose " + player.getName() + "! Your opponent is Frieza.");
                    System.out.println();

                    // Keep track of battle log for saving to file later
                    StringBuilder battleLog = new StringBuilder();
                    battleLog.append("=== Battle Report ===\n");
                    battleLog.append("Fighter: " + player.getName() + "\n");
                    battleLog.append("Opponent: Frieza\n\n");

                    // Battle loop
                    while (player.getHealth() > 0 && enemy.getHealth() > 0) {

                        System.out.println("--- Your turn ---");
                        System.out.println(player.getName() + " health: " + player.getHealth());
                        System.out.println("Frieza health: " + enemy.getHealth());
                        System.out.println();

                        System.out.println("What do you want to do?");
                        System.out.println("1. Attack");

                        if (player instanceof Saiyan) {
                            System.out.println("2. Transform");
                        }

                        if (player instanceof Namekian) {
                            System.out.println("2. Regenerate");
                        }

                        System.out.print("Enter your choice: ");
                        String action = scanner.nextLine().trim();
                        System.out.println();

                        if (action.equals("1")) {
                            player.attack();
                            int damage = player.getPowerLevel() / 100;
                            enemy.takeDamage(damage);
                            battleLog.append(player.getName() + " attacked for " + damage + " damage.\n");

                            // Play attack sound
                            try {
                                SoundPlayer.playSound("sounds/goku-kamehameha-sound-effect.wav");
                                Thread.sleep(3000);
                            } catch (InterruptedException e) {
                                System.out.println("Sound interrupted.");
                            }

                        } else if (action.equals("2") && player instanceof Saiyan saiyan) {
                            saiyan.transform();
                            battleLog.append(player.getName() + " transformed! New power: " + player.getPowerLevel() + "\n");

                            // Play transform sound
                            try {
                                SoundPlayer.playSound("sounds/super-saiyan-transformation.wav");
                                Thread.sleep(3000);
                            } catch (InterruptedException e) {
                                System.out.println("Sound interrupted.");
                            }

                        } else if (action.equals("2") && player instanceof Namekian namekian) {
                            namekian.regenerate();
                            battleLog.append(player.getName() + " regenerated! Health: " + player.getHealth() + "\n");

                        } else {
                            System.out.println("Invalid choice. You lost your turn!");
                            battleLog.append(player.getName() + " lost their turn.\n");
                        }

                        System.out.println();

                        // Frieza fights back
                        if (enemy.getHealth() > 0) {
                            System.out.println("--- Frieza's turn ---");
                            enemy.attack();
                            int friezaDamage = enemy.getPowerLevel() / 100;
                            player.takeDamage(friezaDamage);
                            battleLog.append("Frieza attacked for " + friezaDamage + " damage.\n");
                            System.out.println();
                        }
                    }

                    // Battle result
                    System.out.println("=== Battle Over ===");
                    String result;

                    if (player.getHealth() <= 0 && enemy.getHealth() <= 0) {
                        result = "It's a tie! Both fighters are down!";
                    } else if (player.getHealth() <= 0) {
                        result = player.getName() + " has been defeated. Frieza wins!";
                    } else {
                        result = "Frieza has been defeated! " + player.getName() + " wins!";

                        // Play victory sound
                        try {
                            SoundPlayer.playSound("sounds/dbz-victory.wav");
                            Thread.sleep(3000);
                        } catch (InterruptedException e) {
                            System.out.println("Sound interrupted.");
                        }
                    }

                    System.out.println(result);
                    battleLog.append("\nResult: " + result + "\n");
                    System.out.println();

                    // Automatically save the battle log to file
                    saveBattleReport(battleLog.toString());
                }

                case "6" -> {
                    // Manually save the team report to file
                    if (team.isEmpty()) {
                        System.out.println("Your team is empty. Nothing to save!");
                    } else {
                        StringBuilder report = new StringBuilder();
                        report.append("=== Battle Report ===\n");
                        report.append("Team size: " + team.size() + " fighters\n\n");

                        int totalPower = 0;

                        for (Fighter fighter : team) {
                            totalPower += fighter.getPowerLevel();
                            String type = (fighter instanceof Saiyan) ? "Saiyan" : "Namekian";
                            report.append("- " + fighter.getName()
                                    + " | Type: " + type
                                    + " | Power: " + fighter.getPowerLevel()
                                    + " | Health: " + fighter.getHealth() + "\n");
                        }

                        report.append("\nTotal team power: " + totalPower + "\n");

                        saveBattleReport(report.toString());
                    }
                    System.out.println();
                }

                case "0" -> {
                    // Exit the program
                    System.out.println("Thanks for playing DBZ Battle Arena. Goodbye!");
                    running = false;
                }

                default -> {
                    System.out.println("Invalid choice. Please enter a number from the menu.");
                    System.out.println();
                }
            }
        }

        scanner.close();
    }

        // Saves the battle report to transactions.txt
        private static void saveBattleReport(String content) {
            try {
                // true means append to the file instead of overwriting it
                FileWriter writer = new FileWriter("transactions.txt", true);
                writer.write(content);
                writer.write("\n---\n\n");
                writer.close();
                System.out.println("Battle report saved to transactions.txt!");
            } catch (IOException e) {
                System.out.println("Could not save the battle report.");
            }
        }
    }