/**
 * Exception thrown when there is insufficient food of a specific type
 * to feed an animal.
 */
public class NotEnoughFoodException extends Exception{
    /**
     * Constructs a new NotEnoughFoodException with a detailed error message
     * indicating which type of food is insufficient.
     *
     * @param typeOfFood The type of food that is insufficient (e.g., Meat, Plant).
     */
    public NotEnoughFoodException(String typeOfFood){
        super("Error: Not enough " + typeOfFood);
    }
}
