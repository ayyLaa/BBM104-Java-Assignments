/**
 * Thrown when a requested academic entity is not found in the system.
 *
 * This is the base exception for more specific missing entity types.
 */
public class NonExistentEntityException extends Exception {
    public NonExistentEntityException(String message) {
        super(message);
    }
}

/**
 * Thrown when a student with the given ID does not exist.
 */
class NonExistentStudentException extends NonExistentEntityException {
    public NonExistentStudentException(int studentId) {
        super("Student Not Found with ID " + studentId);
    }
}

/**
 * Thrown when an academic staff member with the given ID does not exist.
 */
class NonExistentAcademicMemberException extends NonExistentEntityException {
    public NonExistentAcademicMemberException(int academicMemberId) {
        super("Academic Member Not Found with ID " + academicMemberId);
    }
}

/**
 * Thrown when a department with the specified code is not found.
 */
class NonExistentDepartmentException extends NonExistentEntityException {
    public NonExistentDepartmentException(String departmentCode){
        super("Department Not Found with code " + departmentCode);
    }
}

/**
 * Thrown when a program with the specified code is not found.
 */
class NonExistentProgramException extends NonExistentEntityException {
    public NonExistentProgramException(String programCode){
        super("Program " + programCode + " Not Found");
    }
}

/**
 * Thrown when a course with the specified code is not found.
 */
class NonExistentCourseException extends NonExistentEntityException {
    public NonExistentCourseException(String courseCode){
        super("Course " + courseCode + " Not Found");
    }
}
