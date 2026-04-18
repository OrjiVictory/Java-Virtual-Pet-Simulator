/**
 * This class handles the save file
 */

import java.io.*;
import java.util.Scanner;

public class SaveManager {
    private static final String SAVE_FILE = "Save_Load.txt";
    private static int daysSurvived;

    public static void saveGame(VirtualPet pet, int days) throws FileNotFoundException{
        PrintWriter writer = new PrintWriter(new File(SAVE_FILE));
            writer.println("PetName:" + pet.getName());
            writer.println("Hunger:" + pet.getHunger());
            writer.println("Happiness:" + pet.getHappiness());
            writer.println("Energy:" + pet.getEnergy());
            writer.println("IsSick:" + pet.isSick());
            writer.println("DaysSurvived:" + days);
            System.out.println("✅ Game saved!");
    writer.close();

    }

    public static VirtualPet loadGame() throws FileNotFoundException{
        File file = new File(SAVE_FILE);
        if (!file.exists()) {
            System.out.println(" No save file found.");
            return null;
        }

        Scanner scanner = new Scanner(file);
            String name = "";
            int hunger = 50, happiness = 50, energy = 50;
            boolean isSick = false;
            daysSurvived = 0;

            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                String[] parts = line.split(":", 2);
                if (parts.length < 2) continue;

                switch (parts[0]) {
                    case "PetName" -> name = parts[1];
                    case "Hunger" -> hunger = Integer.parseInt(parts[1]);
                    case "Happiness" -> happiness = Integer.parseInt(parts[1]);
                    case "Energy" -> energy = Integer.parseInt(parts[1]);
                    case "IsSick" -> isSick = Boolean.parseBoolean(parts[1]);
                    case "DaysSurvived" -> daysSurvived = Integer.parseInt(parts[1]);
                }
            }

            VirtualPet pet = new VirtualPet(name);
            pet.setHunger(hunger);
            pet.setHappiness(happiness);
            pet.setEnergy(energy);
            pet.setSick(isSick);

            System.out.println("✅ Game loaded!");
            return pet;
    }

    public static int getDaysSurvived() {
        return daysSurvived;
    }
}
