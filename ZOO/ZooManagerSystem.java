import java.io.*;
import java.util.*;

/**
 * Manages the entire zoo system.
 * Provides methods to load data from files and process operations.
 */
public class ZooManagerSystem {
    private Map<Integer, Person> persons = new HashMap<>();
    private Map<String,Animal> animals = new HashMap<>();
    private Map<String, Double> food = new HashMap<>();

    public ZooManagerSystem() {}

    public static List<String[]> readTxt(String fileName){
        List<String[]> list = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(fileName))){
            String line;
            while((line = br.readLine()) != null){
                String[] parts = line.split(",");
                list.add(parts);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return list;
    }

    /**
     * Loads animals from a file and writes initialization messages to output.
     * Handles multiple species and dynamically creates corresponding objects.
     *
     * @param InputFileName  the file containing animal data
     * @param OutputFileName the output file
     */
    public void loadAnimals(String InputFileName, String OutputFileName) {
        List<String[]> animals = readTxt(InputFileName);
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(OutputFileName, true))) {
            writer.write("***********************************");
            writer.newLine();
            writer.write("***Initializing Animal information***");

        for(int i = 0; i < animals.size(); i++){
            String typeOfAnimal = animals.get(i)[0];
            String animalName = animals.get(i)[1];
            int animalAge = Integer.parseInt(animals.get(i)[2]);
            // Create and initialize the objects
            if(typeOfAnimal.equals("Lion")){
                Animal lion = new Lion(animalName, animalAge);
                this.animals.put(animalName, lion);
            }
            else if(typeOfAnimal.equals("Elephant")){
                Animal elephant = new Elephant(animalName, animalAge);
                this.animals.put(animalName, elephant);
            }
            else if(typeOfAnimal.equals("Penguin")){
                Animal penguin = new Penguin(animalName, animalAge);
                this.animals.put(animalName, penguin);
            }
            else{
                Animal chimpanzee = new Chimpanzee(animalName, animalAge);
                this.animals.put(animalName, chimpanzee);
            }
            writer.newLine();
            writer.write("Added new " + typeOfAnimal + " with name " + animalName + " aged " + animalAge + ".");
        }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Loads persons (visitors or personnel) from a file and writes initialization messages to output.
     * Throws exception on duplicate ID entries.
     *
     * @param InputFileName  the file containing person data
     * @param OutputFileName the output file for logs
     * @throws IOException if I/O error occurs
     * @throws DuplicateIDException if a duplicate person ID is found
     */
    public void loadPersons(String InputFileName, String OutputFileName) throws IOException, DuplicateIDException {
        List<String[]> persons = readTxt(InputFileName);
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(OutputFileName, true))) {
            writer.newLine();
            writer.write("***********************************");
            writer.newLine();
            writer.write("***Initializing Visitor and Personnel information***");
            for (int j = 0; j < persons.size(); j++) {
                try{
                    String typeOfPerson = persons.get(j)[0];
                    String personName = persons.get(j)[1];
                    int personID = Integer.parseInt(persons.get(j)[2]);
                    // Check if person with this ID already exists
                    if(this.persons.containsKey(personID)){
                        throw new DuplicateIDException(personID);
                    }
                    if (typeOfPerson.equals("Visitor")) {
                        Person visitor = new Visitor(personName, personID);
                        this.persons.put(personID, visitor);
                    } else {
                        Person personnel = new Personnel(personName, personID);
                        this.persons.put(personID, personnel);
                }
                    writer.newLine();
                    writer.write("Added new " + typeOfPerson + " with id " + personID + " and name " + personName + ".");
            }catch(DuplicateIDException e){
                writer.write(e.getMessage());
            }
        }
    }catch (IOException e) {
            e.printStackTrace();
        }}

    /**
     * Loads available food stock from a file and writes it to output.
     *
     * @param InputFileName  the file containing food data
     * @param OutputFileName the output file for logs
     */
    public void loadFoods(String InputFileName, String OutputFileName) {
        List<String[]> foods = readTxt(InputFileName);
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(OutputFileName, true))) {
            writer.newLine();
            writer.write("***********************************");
            writer.newLine();
            writer.write("***Initializing Food Stock***");
            for (int k = 0; k < foods.size(); k++) {
                String typeOfFood = foods.get(k)[0];
                double foodAmount = Double.parseDouble(foods.get(k)[1]);
                this.food.put(typeOfFood, foodAmount);
                writer.newLine();
                writer.write("There are " + String.format(Locale.US,"%.3f", foodAmount) + " kg of " + typeOfFood + " in stock");
            }
            writer.newLine();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Loads and executes commands such as feeding animals and animal visitations.
     * Handles exceptions for unknown persons and animals, unauthorized actions, and invalid inputs.
     *
     *
     * @param InputFileName  the file containing commands
     * @param OutputFileName the output file for logs
     */
    public void loadCommands(String InputFileName, String OutputFileName) {
        List<String[]> commands = readTxt(InputFileName);
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(OutputFileName, true))) {
        for (int z = 0; z < commands.size(); z++) {
            String command = commands.get(z)[0];
                try{
                    if (command.equals("Animal Visitation")) {
                            int personID = Integer.parseInt(commands.get(z)[1]);
                            String animalName = commands.get(z)[2];
                            Person person = persons.get(personID);
                            if(person == null){
                                throw new UnknownPersonException(personID);
                            }
                            Animal a = animals.get(animalName);
                            person.visit(a, animalName, writer);
                    }
                    else if (command.equals("Feed Animal")){
                            int personID = Integer.parseInt(commands.get(z)[1]);
                            String animalName = commands.get(z)[2];
                            int numberOfMeals = Integer.parseInt(commands.get(z)[3]);
                            Person person = persons.get(personID);
                            if(person == null){
                                throw new UnknownPersonException(personID);
                            }
                            Animal a = animals.get(animalName);
                            person.feed(a, animalName, numberOfMeals, this.food, writer);
                    }
                    else{
                        writer.write("***********************************");
                        writer.newLine();
                        writer.write("***Processing new Command***");
                        writer.newLine();
                        writer.write("Listing available Food Stock:");
                        writer.newLine();
                        writer.write("Plant: " + String.format(Locale.US,"%.3f", this.food.get("Plant")) + " kgs");
                        writer.newLine();
                        writer.write("Fish: " + String.format(Locale.US,"%.3f", this.food.get("Fish"))  + " kgs");
                        writer.newLine();
                        writer.write("Meat: " + String.format(Locale.US,"%.3f", this.food.get("Meat")) + " kgs");
                    }
                } catch (NumberFormatException e){
                    writer.write("***********************************");
                    writer.newLine();
                    writer.write("***Processing new Command***");
                    writer.newLine();
                    writer.write("Error processing command: " + String.join(",", commands.get(z)));
                    writer.newLine();
                    writer.write("Error:" + e.getMessage());
                } catch (UnknownPersonException e){
                    writer.write("***********************************");
                    writer.newLine();
                    writer.write("***Processing new Command***");
                    writer.newLine();
                    writer.write(e.getMessage());
            } catch (UnauthorizedActionException | UnknownAnimalException e){
                    writer.write(e.getMessage());
                }
            writer.newLine();
        }
        }catch (IOException e){
            e.printStackTrace();
        }
    }
}