/**
 * Exception thrown when an unknown animal is referenced by name,
 * indicating that no animal with the specified name exists in the system.
 */
public class UnknownAnimalException extends Exception {
    /**
     * Constructs a new UnknownAnimalException with a custom error message
     * indicating that no animal with the specified name was found.
     *
     * @param name The name of the animal that could not be found.
     */
    public UnknownAnimalException(String name) {
        super("Error: There are no animals with the name " + name + ".");
    }
}
