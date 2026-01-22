/**
 * Entry point of the student management system.
 * <p>
 * This class is responsible for:Reading input file paths from command-line arguments,
 * initializing the StudentManagementSystem, calling all loading and reporting methods in proper sequence.
 * Maintaining the correct order of operations so that dependencies
 * (like departments before programs, and courses before assignments) are handled properly.
 */
public class Main {
    public static void main(String[] args) {

        String personFile = args[0];
        String departmentFile = args[1];
        String programFile = args[2];
        String courseFile = args[3];
        String assignmentFile = args[4];
        String gradeFile = args[5];
        String outputFile = args[6];

        StudentManagementSystem studentManagementSystem = new StudentManagementSystem();

        studentManagementSystem.loadPersons(personFile, outputFile);
        studentManagementSystem.loadDepartments(departmentFile, outputFile);
        studentManagementSystem.loadPrograms(programFile, outputFile);
        studentManagementSystem.loadCourses(courseFile, outputFile);
        studentManagementSystem.loadAssignments(assignmentFile, outputFile);
        studentManagementSystem.loadGrades(gradeFile, outputFile);
        studentManagementSystem.printAcademicMembers(outputFile);
        studentManagementSystem.printStudents(outputFile);
        studentManagementSystem.printDepartments(outputFile);
        studentManagementSystem.printPrograms(outputFile);
        studentManagementSystem.printCourses(outputFile);
        studentManagementSystem.printCourseReport(outputFile);
        studentManagementSystem.printStudentReport(outputFile);

    }
}