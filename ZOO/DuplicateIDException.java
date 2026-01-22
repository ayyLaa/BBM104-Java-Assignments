/**
 * Exception thrown when attempting to add a person (personnel or visitor)
 * with an ID that already exists in the system.
 */
public class DuplicateIDException extends Exception{
    /**
     * Constructs a new DuplicateIDException with a detailed error message
     * indicating the duplicate ID.
     *
     * @param id The duplicate ID that caused the exception.
     */
    public DuplicateIDException(int id){
        super("Error: There already exists a personnel or visitor with the id " + id);
    }
}
