import java.io.BufferedWriter;
import java.io.IOException;

/**
 * Report interface that enforces a reporting capability for any class that implements it.
 * <p>
 * This interface is used by classes such as {@code Student} and {@code Course} to generate
 * detailed reports about their internal state and relationships (e.g., enrolled students, grades, GPA).
 * <p>
 * Implementing classes must override {@code getReport()} to write their custom report output
 * using the provided {@link BufferedWriter}.
 */
public interface Report {
    /**
     * Writes a formatted report of the object to the specified {@link BufferedWriter}.
     *
     * @param bw the BufferedWriter to which the report is written
     * @throws IOException if writing to the file fails
     */
    void getReport(BufferedWriter bw) throws IOException;
}
