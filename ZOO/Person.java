import java.io.BufferedWriter;
import java.io.IOException;
import java.util.Map;

/**
 * Abstract class representing a person in the zoo system.
 * Can be either a visitor or personnel with an ID and name.
 */
public abstract class Person {
    private String name;
    private int ID;
    public Person(String name, int ID) {
        this.name = name;
        this.ID = ID;
    }
    public String getName() {
        return name;
    }

    /**
     * Performs a visit action for the given animal.
     *
     * @param a The animal being visited.
     * @param animalName The name used to identify the animal.
     * @param writer The BufferedWriter used for output.
     * @throws UnknownAnimalException If the animal is not recognized.
     * @throws UnknownPersonException If the person is not allowed to visit.
     * @throws IOException If writing fails.
     */
    public abstract void visit (Animal a, String animalName, BufferedWriter writer) throws UnknownAnimalException, UnknownPersonException, IOException;

    /**
     * Performs a feed action on the given animal.
     *
     * @param a The animal to feed.
     * @param animalName The name used to identify the animal.
     * @param numberOfMeals The number of meals to provide.
     * @param food The current food stock.
     * @param writer The BufferedWriter used for output.
     * @throws UnknownAnimalException If the animal is not recognized.
     * @throws UnknownPersonException If the person is not authorized to feed.
     * @throws UnauthorizedActionException If feeding is not permitted.
     * @throws IOException If writing fails.
     */
    public abstract void feed(Animal a, String animalName, int numberOfMeals,  Map<String, Double> food, BufferedWriter writer) throws UnknownAnimalException, UnknownPersonException, UnauthorizedActionException, IOException;
}

/**
 * Visitor class extends Person and represents a regular zoo visitor.
 * Visitors can visit animals but cannot feed them.
 */
class Visitor extends Person {
    public Visitor(String name, int ID) {
        super(name, ID);
    }
    public void visit (Animal a, String animalName, BufferedWriter writer) throws IOException, UnknownAnimalException {
            writer.write("***********************************");
            writer.newLine();
            writer.write("***Processing new Command***");
            writer.newLine();
            writer.write(getName() + " tried to register for a visit to " + animalName + ".");
            writer.newLine();
            // Check if animal exists
            if(a == null){
               throw new UnknownAnimalException(animalName);
            }
            writer.write(getName() + " successfully visited " + a.getName() + ".");
    }
    public void feed(Animal a, String animalName, int numberOfMeals,  Map<String, Double> food, BufferedWriter writer) throws UnauthorizedActionException, IOException {
            writer.write("***********************************");
            writer.newLine();
            writer.write("***Processing new Command***");
            writer.newLine();
            writer.write(getName() + " tried to feed " + animalName);
            writer.newLine();
            // Visitors are not authorized to feed animals
            throw new UnauthorizedActionException();
    }
}

/**
 * Personnel class extends Person and represents zoo staff who can both visit and feed animals.
 * During visits personnel is cleaning the habitat.
 */
class Personnel extends Person {
    public Personnel(String name, int ID) {
        super(name, ID);
    }
    public void visit (Animal a, String animalName, BufferedWriter writer) throws IOException, UnknownAnimalException {
            writer.write("***********************************");
            writer.newLine();
            writer.write("***Processing new Command***");
            writer.newLine();
            writer.write(getName() + " attempts to clean " + animalName + "'s habitat.");
            writer.newLine();
            // Check if animal exists
            if(a == null){
                throw new UnknownAnimalException(animalName);
            }
            writer.write(getName() + " started cleaning " + a.getName() + "'s habitat.");
            writer.newLine();
            writer.write("Cleaning " + a.getName() + "'s habitat: " + a.cleanHabitat());
    }
    public void feed(Animal a, String animalName, int numberOfMeals,  Map<String, Double> food, BufferedWriter writer) throws UnknownAnimalException, UnknownPersonException, IOException{
                try{
                    writer.write("***********************************");
                    writer.newLine();
                    writer.write("***Processing new Command***");
                    writer.newLine();
                    writer.write(getName() + " attempts to feed " + animalName + ".");
                    writer.newLine();
                    // Check if animal exists
                    if(a == null){
                        throw new UnknownAnimalException(animalName);
                    }
                    // Feed the animal and let the animal class handle meal calculation
                    a.feedAnimal(numberOfMeals, food, writer);
                }catch (NotEnoughFoodException e) {
                    writer.write(e.getMessage());
                }
    }
}