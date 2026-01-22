/**
 * Enum representing standard letter grades and their corresponding numeric values.
 * <p>
 * This enum provides utility methods for converting from string representations,
 * validating grade existence, and retrieving equivalent numeric values.
 */
public enum LetterGrade {
        A1(4.00), A2(3.50), B1(3.00), B2(2.50),
        C1(2.00), C2(1.50), D1(1.00), D2(0.50), F3(0.00);

        private final double value;

        LetterGrade(double value) {
            this.value = value;
        }

        public double getValue() {
            return value;
        }

        public static LetterGrade fromString(String grade){
            return  LetterGrade.valueOf(grade);
        }

    /**
     * Checks whether the given grade string matches any defined letter grade.
     *
     * @param grade the grade string to check
     * @return true if the grade exists in the enum, false otherwise
     */
        public static boolean contains(String grade){
            for (LetterGrade letterGrade : LetterGrade.values()) {
                if (letterGrade.name().equalsIgnoreCase(grade)) {
                    return true;
                }
            }
            return false;
        }
    }


