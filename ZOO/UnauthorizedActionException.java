/**
 * Exception thrown when a visitor attempts an unauthorized action,
 * such as feeding an animal, which they do not have permission to perform.
 */
public class UnauthorizedActionException extends Exception{
    /**
     * Constructs a new UnauthorizedActionException with a default error message
     * indicating that visitors are not authorized to feed animals.
     */
    public UnauthorizedActionException(){
        super("Error: Visitors do not have the authority to feed animals.");
    }
}
