/**
 * This class handles the actions and effects of those actions to the pet's status.
 */

public class VirtualPet {
    private String name;
    private int hunger;
    private int happiness;
    private int energy;
    private boolean isSick;

    public VirtualPet(String name) {
        this.name = name;
        this.hunger = 50;
        this.happiness = 50;
        this.energy = 50;
        this.isSick = false;
    }

    // Pet Actions
    public void feed() {
        if (hunger == 0) {
            System.out.println(name + " is not hungry.");
        } else {
            hunger = Math.max(0, hunger - 15);
            energy = Math.min(100, energy + 5);
            System.out.println(name + " is eating... Hunger decreased slightly!");
        }
        checkHealth();
    }

    public void play() {
        if (energy >= 25) {
            happiness = Math.min(100, happiness + 10);
            hunger = Math.min(100, hunger + 15);
            energy -= 25;
            System.out.println(name + " is playing and seems happy, but also getting hungry!");
        } else {
            System.out.println(name + " is too tired to play!");
        }
        checkHealth();
    }

    public void sleep() {
        if (hunger >= 70) {
            System.out.println(name + " can't sleep. " + name + " is hungry.");
        } else {
            energy = Math.min(100, energy + 20);
            hunger = Math.min(100, hunger + 15);
            System.out.println(name + " is sleeping... Energy restored a little, but hunger increases!");
        }
        checkHealth();
    }

    // Health Check
    private void checkHealth() {
        if (hunger >= 80) {
            isSick = true;
            System.out.println(name + " is very hungry and getting sick!");
        } else if (happiness <= 30) {
            isSick = true;
            System.out.println(name + " is feeling very sad.");
        } else if (energy <= 30) {
            isSick = true;
            System.out.println(name + " is very weak.");
        } else {
            isSick = false;
        }
    }

    // Pet Status Display
    public void displayStatus() {
        System.out.println("===== " + name + "'s Stats =====");
        System.out.println("Hunger: " + hunger);
        System.out.println("Happiness: " + happiness);
        System.out.println("Energy: " + energy);
        System.out.println("Health: " + (isSick ? "Sick" : "Healthy"));
    }


    public String getName() {
        return name;
    }

    public int getHunger() {
        return hunger;
    }

    public int getHappiness() {
        return happiness;
    }

    public int getEnergy() {
        return energy;
    }

    public boolean isSick() {
        return isSick;
    }

    // used for loading saved data
    public void setHunger(int hunger) {
        this.hunger = hunger;
    }

    public void setHappiness(int happiness) {
        this.happiness = happiness;
    }

    public void setEnergy(int energy) {
        this.energy = energy;
    }

    public void setSick(boolean sick) {
        isSick = sick;
    }
}
