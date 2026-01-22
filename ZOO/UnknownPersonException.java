/**
 * Exception thrown when an unknown person (either visitor or personnel) is referenced
 * by their ID, indicating that no person with the specified ID exists in the system.
 */
public class UnknownPersonException extends Exception {
    /**
     * Constructs a new UnknownPersonException with a custom error message
     * indicating that no person with the specified ID was found.
     *
     * @param id The ID of the person that could not be found.
     */
    public UnknownPersonException(int id){
        super("Error: There are no visitors or personnel with the id " + id);
    }
}
