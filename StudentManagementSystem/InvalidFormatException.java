/**
 * Thrown to indicate that the format of a given input is invalid.
 */
public class InvalidFormatException extends Exception {
    public InvalidFormatException(String message) {
        super(message);
    }
}

/**
 * Thrown when an unrecognized or invalid letter grade is encountered.
 */
class InvalidLetterGradesException extends InvalidFormatException {
    public InvalidLetterGradesException(){
        super("Invalid Letter Grade");
    }
}

/**
 * Thrown when an invalid person type (e.g., not "S" or "F") is detected in input.
 */
class InvalidPersonTypeException extends InvalidFormatException {
    public InvalidPersonTypeException() {
        super("Invalid Person Type");
    }
}