import java.io.BufferedWriter;
import java.io.IOException;
import java.util.*;

import static java.lang.Double.NaN;
/**
 * Abstract class representing an academic entity such as a Course, Department, or Program.
 * <p>
 * It provides shared attributes and methods like code, name, and description that all academic entities have.
 */
public abstract class AcademicEntity {
    private String code, name, description;
    public AcademicEntity(String code, String name, String description) {
        this.code = code;
        this.name = name;
        this.description = description;
    }
    public AcademicEntity(){}
    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public abstract String toString();
}

/**
 * Represents a course in the academic system.
 *
 * Stores course-related information such as department, credits, semester, instructor,
 * enrolled students, and grade distribution.
 * Implements the {@code Report} interface to generate a detailed report.
 * Calculates average grade based on dynamic grade entries and handles formatting output properly.
 */
class Course extends AcademicEntity implements Report {
    private String department, semester, programCode;
    private int credits;
    private List<Student> enrolledStudents = new ArrayList<>();
    private AcademicMember courseInstructor;
    private Map<String, Integer> grades = new HashMap<>();
    public Course() {}
    public Course(String code, String name, String department, String semester, String programCode, int credits, String description) {
        super(code, name, description);
        this.department = department;
        this.semester = semester;
        this.programCode = programCode;
        this.credits = credits;

    }
    public String getDepartment() {
        return department;
    }
    public void setDepartment(String department) {
        this.department = department;
    }
    public String getSemester() {
        return semester;
    }
    public void setSemester(String semester) {
        this.semester = semester;
    }
    public String getProgramCode() {
        return programCode;
    }
    public void setProgramCode(String programCode) {
        this.programCode = programCode;
    }
    public int getCredits() {
        return credits;
    }
    public void setCredits(int credits) {
        this.credits = credits;
    }
    public List<Student> getEnrolledStudents() {
        return enrolledStudents;
    }
    public void setEnrolledStudents(List<Student> enrolledStudents) {
        this.enrolledStudents = enrolledStudents;
    }
    public AcademicMember getCourseInstructor() {
        return courseInstructor;
    }
    public void setCourseInstructor(AcademicMember courseInstructor) {
        this.courseInstructor = courseInstructor;
    }
    public Map<String, Integer> getGrades() {
        return grades;
    }
    public void setGrades(Map<String, Integer> grades) {
        this.grades = grades;
    }
    /**
     * Calculates the average grade for the course based on grade values and student count.
     *
     * @return average grade (4.0 scale), or NaN if no grades exist
     */
    public double averageGrade() {
        int count = 0;
        double value = 0;

        for(Map.Entry<String, Integer> e : grades.entrySet()){
            String grade = e.getKey();
            count += e.getValue();
            LetterGrade grade1 = LetterGrade.fromString(grade);
            value += grade1.getValue()*e.getValue();
        }
        return value / count;
    }
    public void gradeDistribution(){}
    public String toString(){
        return "Course Code: " + this.getCode() + "\n"
                + "Name: " + this.getName() + "\n"
                + "Department: " + this.getDepartment() + "\n"
                + "Credits: " + this.getCredits() + "\n"
                + "Semester: " + this.getSemester() + "\n";
    }
    /**
     * Writes a full course report, including instructor, enrolled students, grade distribution, and average grade.
     *
     * @param bw BufferedWriter for output
     * @throws IOException if writing to file fails
     */
    public void getReport(BufferedWriter bw) throws IOException {
        bw.write(toString() );
        bw.newLine();

        if(courseInstructor != null){
            bw.write("Instructor: " + courseInstructor.getName() + "\n");
        } else {
            bw.write("Instructor: Not assigned\n");
        }
        bw.newLine();
        bw.write("Enrolled Students:\n");
        for(Student s : enrolledStudents){
            bw.write("- " + s.getName() + " (ID: " + s.getId() + ")\n");
        }
        bw.newLine();
        bw.write("Grade Distribution:\n");
        Map<String, Integer> sortedGrades = new TreeMap<>(grades);
        for(Map.Entry<String, Integer> e : sortedGrades.entrySet()){
            String grade = e.getKey();
            int count = e.getValue();
            bw.write(grade + ": " + count + "\n");
        }
        bw.newLine();
        if(!Double.isNaN(averageGrade())){
            bw.write("Average Grade: " + String.format(Locale.US,"%.2f", averageGrade()) + "\n");
        } else{
            bw.write("Average Grade: 0.00\n");
        }

    }
}

/**
 * Represents a university department.
 * Stores its basic details and optionally the assigned department head.
 */
class Department extends AcademicEntity {
    private Person head = null;
    public Department() {}
    public Department(String code, String name, String description, Person head) {
        super(code, name, description);
        this.head = head;
    }
    public String toString(){
        if(head == null){
            return "Department Code: " + this.getCode() + "\n"
                    + "Name: " + this.getName() + "\n"
                    + "Head: Not assigned" + "\n";
        } else {
            return "Department Code: " + this.getCode() + "\n"
                    + "Name: " + this.getName() + "\n"
                    + "Head: " + this.getHead().getName() + "\n";
        }
    }

    public Person getHead() {
        return head;
    }

    public void setHead(Person head) {
        this.head = head;
    }
}

/**
 * Represents an academic program offered by a department.
 * Includes fields like degree level, total credits, and associated courses.
 *
 * Courses are stored and printed by their code in order.
 */
class Program extends AcademicEntity {
    private String department, degreeLevel;
    private int totalCredits;
    private List<Course> courses = new ArrayList<>();
    public Program() {}
    public Program(String code, String name, String description, String department, String degreeLevel, int totalCredits) {
        super(code, name, description);
        this.department = department;
        this.degreeLevel = degreeLevel;
        this.totalCredits = totalCredits;
    }
    public String getDepartment() {
        return department;
    }
    public void setDepartment(String department) {
        this.department = department;
    }
    public String getDegreeLevel() {
        return degreeLevel;
    }
    public void setDegreeLevel(String degreeLevel) {
        this.degreeLevel = degreeLevel;
    }
    public int getTotalCredits() {
        return totalCredits;
    }
    public void setTotalCredits(int totalCredits) {
        this.totalCredits = totalCredits;
    }
    public List<Course> getCourses() {
        return courses;
    }
    public void setCourses(List<Course> courses) {
        this.courses = courses;
    }
    public String toString(){
        StringBuilder courseCodes = new StringBuilder();
        if(courses.isEmpty()){
            courseCodes.append("- ");
        }
        else {
            courseCodes.append("{");
            for (int i = 0; i < courses.size(); i++) {
                courseCodes.append(courses.get(i).getCode());
                if (i < courses.size() - 1) {
                    courseCodes.append(",");
                }
            }
            courseCodes.append("}");
        }
        return "Program Code: " + this.getCode() + "\n"
                + "Name: " + this.getName() + "\n"
                + "Department: " + this.getDepartment() + "\n"
                + "Degree Level: " + this.getDegreeLevel() + "\n"
                + "Required Credits: " + this.getTotalCredits() + "\n"
                + "Courses: " + courseCodes.toString() + "\n";
    }
}