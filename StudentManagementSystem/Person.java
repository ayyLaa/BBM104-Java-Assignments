import java.io.BufferedWriter;
import java.io.IOException;
import java.util.*;

/**
 * Abstract base class representing a person in the university system.
 * <p>
 * Common attributes include ID, name, email, and department.
 */
public abstract class Person {
    private int id;
    private String name, email, department;
    public Person(){}
    public Person(int id, String name, String email, String department) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.department = department;
    }
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public String getDepartment() {
        return department;
    }
    public void setDepartment(String department) {
        this.department = department;
    }
    public abstract String toString();

}

/**
 * Represents a student in the system.
 * <p>
 * Tracks enrolled and completed courses, and supports GPA calculation.
 * GPA depends on course credits and grade values,
 * and completed courses are sorted by grade for reporting.
 */
class Student extends Person {
    public Student(int id, String name, String email, String department) {
        super(id, name, email, department);
    }
    private List<Course> enrolledCourses = new ArrayList<>();
    private Map<Course, String> completedCourses = new LinkedHashMap<>();
    public List<Course> getEnrolledCourses() {
        return enrolledCourses;
    }
    public void setEnrolledCourses(List<Course> enrolledCourses) {
        this.enrolledCourses = enrolledCourses;
    }
    public Map<Course, String> getCompletedCourses() {
        return completedCourses;
    }
    public void setCompletedCourses(Map<Course, String> completedCourses) {
        this.completedCourses = completedCourses;
    }
    /**
     * Calculates GPA based on completed courses and their grades.
     *
     * @return GPA value in 4.00 scale
     */
    public double calculateGPA() {
        double sum = 0;
        double sumOfCredits = 0;
        for (Map.Entry<Course, String> e : completedCourses.entrySet()) {
            Course c = e.getKey();
            sumOfCredits += c.getCredits();
            LetterGrade grade1 = LetterGrade.fromString(e.getValue());
            sum += grade1.getValue()*c.getCredits();
        }
        return sum / sumOfCredits;
    }
    public String toString() {
        return "Student ID: " + this.getId() + "\n"
                + "Name: " + this.getName() + "\n"
                + "Email: " + this.getEmail() + "\n"
                + "Major: " + this.getDepartment() + "\n"
                + "Status: Active\n";
    }
    /**
     * Generates a detailed student report, including:
     * - Basic info
     * - Enrolled courses (sorted by code)
     * - Completed courses (sorted by grade)
     * - GPA
     *
     * @param bw the BufferedWriter to write the report to
     * @throws IOException if file writing fails
     */
    public void getReport(BufferedWriter bw) throws IOException {
        bw.write(toString() );
        bw.newLine();
        bw.newLine();
        enrolledCourses.sort(Comparator.comparing(Course::getCode));
        bw.write("Enrolled Courses:\n");
        for(Course c : enrolledCourses){
            bw.write("- " + c.getName() + " (" + c.getCode() + ")\n");
        }
        bw.newLine();
        bw.write("Completed Courses:\n");


        for(Map.Entry<Course, String> e : completedCourses.entrySet()){
            bw.write("- " + e.getKey().getName() + " (" + e.getKey().getCode() + "): " + e.getValue() + "\n");
        }
        bw.newLine();
        if(!Double.isNaN(calculateGPA())){
            bw.write("GPA: " + String.format(Locale.US,"%.2f", calculateGPA()) + "\n");
        } else{
            bw.write("GPA: 0.00\n");
        }
    }
}
/**
 * Represents an academic staff member.
 * <p>
 * Tracks courses taught and optionally a department where the person is a head.
 * Each academic can only be head of one department, which is enforced externally.
 */
class AcademicMember extends Person {

    public AcademicMember(int id, String name, String email, String department) {
        super(id, name, email, department);
    }
    public AcademicMember() {}
    private Department headOfDepartment = null;
    private List<Course> taughtCourses = new ArrayList<>();
    public String toString() {
        return "Faculty ID: " + this.getId() + "\n"
                + "Name: " + this.getName() + "\n"
                + "Email: " + this.getEmail() + "\n"
                + "Department: " + this.getDepartment() + "\n";
    }
    public List<Course> getTaughtCourses() {
        return taughtCourses;
    }
    public void setTaughtCourses(List<Course> taughtCourses) {
        this.taughtCourses = taughtCourses;
    }

    public Department getHeadOfDepartment() {
        return headOfDepartment;
    }

    public void setHeadOfDepartment(Department headOfDepartment) {
        this.headOfDepartment = headOfDepartment;
    }
}
