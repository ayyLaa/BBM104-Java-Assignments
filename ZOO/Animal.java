import java.io.BufferedWriter;
import java.io.IOException;
import java.util.*;

/**
 * Abstract class representing a general animal in the zoo.
 * Each animal has a name, an age.
 * Provides methods for cleaning the habitat and feeding.
 */
public abstract class Animal {
    private String name;
    private int age;
    public Animal(){}
    public Animal(String name, int age) {
        this.name = name;
        this.age = age;
    }
    public String getName() {
        return name;
    }
    public int getAge() {
        return age;
    }

    /**
     * Defines how the animal's habitat should be cleaned.
     *
     * @return a description of the cleaning procedure
     */
    public abstract String cleanHabitat();

    /**
     * Feeds the animal based on number of meals and available food stock.
     *
     * @param numberOfMeals number of meals to feed
     * @param food a map containing current food stock
     * @param writer writer to output
     * @throws NotEnoughFoodException if the stock is insufficient
     * @throws IOException if writing to output fails
     */
    public abstract void feedAnimal(int numberOfMeals, Map<String, Double> food, BufferedWriter writer) throws NotEnoughFoodException, IOException;
}

/**
 * Lion class extends Animal and representing a lion in the zoo.
 * Lions eat meat, with meal size depending on age.
 */
class Lion extends Animal {
    public Lion(String name, int age) {
        super(name, age);
    }
    public String cleanHabitat() {
        return "Removing bones and refreshing sand.";
    }
    public void feedAnimal(int numberOfMeals,  Map<String, Double> food, BufferedWriter writer) throws IOException, NotEnoughFoodException {
        // Calculate meal size based on age
        double mealSize = 5.0 + (getAge() - 5) * 0.05;
        double givenMeal = mealSize * numberOfMeals;
        // Check if there's enough meat
        if (givenMeal > food.get("Meat")) {
            throw new NotEnoughFoodException("Meat");
        }
        // Deduct from stock and write feeding info
        food.put("Meat", food.get("Meat") - givenMeal);
        writer.write(getName() + " has been given " + String.format(Locale.US, "%.3f", givenMeal) + " kgs of meat");
    }
}

/**
 * Elephant class extends Animal and representing an elephant in the zoo.
 * Elephants consume plants, with meal size depending on age.
 */
class Elephant extends Animal {
    public Elephant(String name, int age) {
        super(name, age);
    }
    public String cleanHabitat() {
        return "Washing the water area.";
    }
    public void feedAnimal(int numberOfMeals, Map<String, Double> food, BufferedWriter writer) throws NotEnoughFoodException, IOException {
        // Calculate meal size based on age
        double mealSize = 10.0 + (getAge() - 20) * 0.015;
        double givenMeal = mealSize * numberOfMeals;
        // Check if there's enough plant
        if (givenMeal > food.get("Plant")) {
            throw new NotEnoughFoodException("Plant");
        }
        // Deduct from stock and write feeding info
        food.put("Plant", food.get("Plant") - givenMeal);
        writer.write(getName() + " has been given " + String.format(Locale.US,"%.3f", givenMeal) + " kgs assorted fruits and hay");
    }
}

/**
 * Penguin class extends Animal and representing a penguin in the zoo.
 * Penguin consumes fish, with meal size depending on age.
 */
class Penguin extends Animal {
    public Penguin(String name, int age) {
        super(name, age);
    }
    public String cleanHabitat() {
        return "Replenishing ice and scrubbing walls.";
    }
    public void feedAnimal(int numberOfMeals, Map<String, Double> food, BufferedWriter writer) throws NotEnoughFoodException, IOException {
        // Calculate meal size based on age
        double mealSize = 3.0 + (getAge() - 4) * 0.04;
        double givenMeal = mealSize * numberOfMeals;
        // Check if there's enough fish
        if (givenMeal > food.get("Fish")) {
            throw new NotEnoughFoodException("Fish");
        }
        // Deduct from stock and write feeding info
        food.put("Fish", food.get("Fish") - givenMeal);
        writer.write(getName() + " has been given " + String.format(Locale.US,"%.3f", givenMeal) + " kgs of various kinds of fish");
    }
}

/**
 * Chimpanzee class extends Animal and representing a chimpanzee in the zoo.
 * Chimpanzees eat a mix of meat and plants; each meal is split equally between the two, again based on ages.
 */
class Chimpanzee extends Animal {
    public Chimpanzee(String name, int age) {
        super(name, age);
    }
    public String cleanHabitat() {
        return "Sweeping the enclosure and replacing branches.";
    }
    public void feedAnimal(int numberOfMeals, Map<String, Double> food, BufferedWriter writer) throws NotEnoughFoodException, IOException{
        // Calculate meal size based on age
        double mealSize = 6.0 + (getAge() - 10) * 0.025;
        double givenMeal = mealSize * numberOfMeals;
        double meatGiven = givenMeal / 2.0;
        double plantGiven = givenMeal / 2.0;
        // Check if there's enough plant and meat
        if (meatGiven > food.get("Meat")) {
            throw new NotEnoughFoodException("Meat");
        }
        if (plantGiven > food.get("Plant")) {
            throw new NotEnoughFoodException("Plant");
        }
        // Deduct from stock and write feeding info
        food.put("Meat", food.get("Meat") - meatGiven);
        food.put("Plant", food.get("Plant") - plantGiven);
        writer.write(getName() + " has been given " + String.format(Locale.US,"%.3f", meatGiven) + " kgs of meat and " + String.format(Locale.US,"%.3f", plantGiven) + " kgs of leaves");
    }
}
