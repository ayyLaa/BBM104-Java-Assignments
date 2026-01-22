import java.io.IOException;

/**
 * Entry point for the Zoo Management System.
 * Handles the initialization and loading of all required data files.
 */
public class Main {
    public static void main(String[] args) throws DuplicateIDException, IOException {
        String animalFile = args[0];
        String personFile = args[1];
        String foodFile = args[2];
        String commandsFile = args[3];
        String outputFile = args[4];

        // Create an instance of the zoo system
        ZooManagerSystem zooManager = new ZooManagerSystem();

        // Load animals, people, food stock, and commands
        zooManager.loadAnimals(animalFile, outputFile);
        zooManager.loadPersons(personFile, outputFile);
        zooManager.loadFoods(foodFile, outputFile);
        zooManager.loadCommands(commandsFile, outputFile);
    }
}