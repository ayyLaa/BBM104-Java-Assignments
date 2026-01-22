import java.io.*;
import java.util.*;

/**
 * StudentManagementSystem handles the core operations of reading, loading, and organizing
 * student, course, department, and academic data from input files, and writing formatted reports to an output file.
 * <p>
 * The system must maintain consistency across multiple data types (Person, Course, Program, etc.)
 * and ensure that relationships like enrollments and assignments are resolved in the correct order and safely.
 * It also enforces constraints such as only one department head per academic member.
 */
public class StudentManagementSystem {

    private Map<String, Person> persons = new HashMap<>();
    private Map<String, AcademicEntity> academicEntities = new HashMap<>();

    public static List<String[]> readTxt(String fileName){
        List<String[]> list = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(fileName))){
            String line;
            while((line = br.readLine()) != null){
                String[] parts = line.split(",");
                list.add(parts);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return list;
    }
    /**
     * Loads and validates person data (students and academic members).
     * Adds valid entries to the `persons` map. Invalid types are caught and logged.
     *
     * @param InputFileName     the path to the input file
     * @param OutputFileName    the path to the output file for logging
     */
    public void loadPersons(String InputFileName, String OutputFileName){
        List<String[]> persons = readTxt(InputFileName);
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(OutputFileName, true))){
            writer.write("Reading Person Information ");
            writer.newLine();

                for (String[] person : persons) {
                    try {
                    String typeOfPerson = person[0];
                    int id = Integer.parseInt(person[1]);
                    String key = typeOfPerson + "-" + id;
                    String name = person[2];
                    String email = person[3];
                    String department = person[4];
                    if (typeOfPerson.equals("S")) {
                        Person student = new Student(id, name, email, department);
                        this.persons.put(key, student);
                    } else if (typeOfPerson.equals("F")) {
                        Person academicMember = new AcademicMember(id, name, email, department);
                        this.persons.put(key, academicMember);
                    } else {
                        throw new InvalidPersonTypeException();
                    }
                } catch (InvalidPersonTypeException e) {
                        writer.write(e.getMessage());
                        writer.newLine();
            }
            }
        }  catch (IOException e) {
            e.printStackTrace();
        }
    }
    /**
     * Loads department data, assigns heads, and adds departments to the system.
     * Ensures that an academic member can only head one department.
     *
     * @param InputFileName     the department input file
     * @param OutputFileName    the output file for error logging
     */
    public void loadDepartments(String InputFileName, String OutputFileName){
        List<String[]> departments = readTxt(InputFileName);

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(OutputFileName, true))){
            writer.write("Reading Departments ");
            writer.newLine();

                for (String[] department : departments) {
                    try {
                    String code = department[0];
                    String name = department[1];
                    String description = department[2];
                    int head_id = Integer.parseInt(department[3]);
                    Person person = this.persons.get("F-" + head_id);
                    if(person == null){
                        AcademicEntity dept = new Department(code, name, description, null);
                        this.academicEntities.put(code, dept);
                        throw new NonExistentAcademicMemberException(head_id);
                    }else if(((AcademicMember) person).getHeadOfDepartment() != null) {
                        AcademicEntity dept = new Department(code, name, description, null);
                        this.academicEntities.put(code, dept);
                        writer.write("Academic member with ID " + head_id + " is already head of another department.");
                        writer.newLine();
                    }else{
                        AcademicEntity dept = new Department(code, name, description, person);
                        this.academicEntities.put(code, dept);
                        ((AcademicMember) person).setHeadOfDepartment((Department) dept);
                    }
                } catch (NonExistentAcademicMemberException e){
                        writer.write(e.getMessage());
                        writer.newLine();
            }
            }
        }  catch (IOException e) {
            e.printStackTrace();
        }
    }
    /**
     * Loads academic programs and associates them with departments.
     *
     * @param InputFileName     the program input file
     * @param OutputFileName    the output file for error logging
     */
    public void loadPrograms(String InputFileName, String OutputFileName){
        List<String[]> programs = readTxt(InputFileName);
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(OutputFileName, true))){
            writer.write("Reading Programs ");
            writer.newLine();
            for(String[] program : programs){
                String code = program[0];
                String name = program[1];
                String description = program[2];
                String department = program[3];
                String degreeLevel = program[4];
                int totalCredits = Integer.parseInt(program[5]);
                AcademicEntity program1 = new Program(code, name, description, department, degreeLevel, totalCredits);
                this.academicEntities.put(code, program1);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    /**
     * Loads courses and links them to their respective programs.
     * Ensures courses reference a valid program.
     *
     * @param InputFileName     the course input file
     * @param OutputFileName    the output file for error logging
     */
    public void loadCourses(String InputFileName, String OutputFileName){
        List<String[]> courses = readTxt(InputFileName);
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(OutputFileName, true))){
            writer.write("Reading Courses ");
            writer.newLine();

                for (String[] course : courses) {
                    try {
                    String code = course[0];
                    String name = course[1];
                    String department = course[2];
                    int credits = Integer.parseInt(course[3]);
                    String semester = course[4];
                    String programCode = course[5];
                    String description = "";
                    AcademicEntity program = this.academicEntities.get(programCode);
                    if (program == null) {
                        throw new NonExistentProgramException(programCode);
                    }
                    AcademicEntity course1 = new Course(code, name, department, semester, programCode, credits, description);
                    this.academicEntities.put(code, course1);
                    Program prog = (Program) program;
                    prog.getCourses().add((Course) course1);
                } catch (NonExistentProgramException e) {
                        writer.write(e.getMessage());
                        writer.newLine();
            }
            }
        }  catch (IOException e) {
            e.printStackTrace();
        }
    }
    /**
     * Loads course assignments for both students and academic staff.
     * Ensures correct linking between students/courses and instructors/courses.
     *
     * @param InputFileName     the assignment input file
     * @param OutputFileName    the output file for error logging
     */
    public void loadAssignments(String InputFileName, String OutputFileName){
        List<String[]> assignments = readTxt(InputFileName);
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(OutputFileName, true))){
            writer.write("Reading Course Assignments ");
            writer.newLine();

                for (String[] assignment : assignments) {
                    try {
                    String typeOfPerson = assignment[0];
                    int personID = Integer.parseInt(assignment[1]);
                    String courseCode = assignment[2];
                    String key = typeOfPerson + "-" + personID;
                    Person person = this.persons.get(key);
                    AcademicEntity academicEntity = this.academicEntities.get(courseCode);
                    Course course = (Course) academicEntity;
                    if (typeOfPerson.equals("S")) {
                        Student student = (Student) person;
                        if(student == null){
                            throw new NonExistentStudentException(personID);
                        }
                        if(course == null){
                            throw new NonExistentCourseException(courseCode);
                        }
                        student.getEnrolledCourses().add(course);
                        course.getEnrolledStudents().add(student);


                    } else if (typeOfPerson.equals("F")) {
                        AcademicMember academicMember = (AcademicMember) person;
                        if(academicMember == null){
                            throw new NonExistentAcademicMemberException(personID);
                        }
                        if(course == null){
                            throw new NonExistentCourseException(courseCode);
                        }
                        course.setCourseInstructor(academicMember);
                        academicMember.getTaughtCourses().add(course);
                    }

                } catch (NonExistentStudentException | NonExistentAcademicMemberException | NonExistentCourseException e) {
                        writer.write(e.getMessage());
                        writer.newLine();
            }
            }
        }  catch (IOException e) {
            e.printStackTrace();
        }
    }
    /**
     * Loads grades, validates them, and updates both student and course data accordingly.
     * Removes the course from the student's enrolled list and adds it to completed.
     *
     * @param InputFileName     the grade input file
     * @param OutputFileName    the output file for error logging
     */
    public void loadGrades(String InputFileName, String OutputFileName){
        List<String[]> grades = readTxt(InputFileName);
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(OutputFileName, true))){
            writer.write("Reading Grades ");
            writer.newLine();

                for (String[] grade : grades) {
                    try {
                    String letterGrade = grade[0];
                    int studentID = Integer.parseInt(grade[1]);
                    String courseCode = grade[2];
                    Person person = this.persons.get("S-" + studentID);
                    Course course = (Course) this.academicEntities.get(courseCode);
                    if (person == null) {
                        throw new NonExistentStudentException(studentID);
                    }
                    if (course == null) {
                            throw new NonExistentCourseException(courseCode);
                        }
                    if(!LetterGrade.contains(letterGrade)){
                            throw new InvalidLetterGradesException();
                        }

                        Student student = (Student) person;
                        student.getCompletedCourses().put(course, letterGrade);
                        student.getEnrolledCourses().remove(course);
                        course.getGrades().put(letterGrade, course.getGrades().getOrDefault(letterGrade, 0) + 1);



                } catch (NonExistentStudentException | NonExistentCourseException | InvalidLetterGradesException e) {
                        writer.write(e.getMessage());
                        writer.newLine();
            }
            }
        }  catch (IOException e) {
            e.printStackTrace();
        }
    }
    /**
     * Writes a formatted list of all academic members to the output file.
     *
     * @param OutputFileName the path to the output file
     */
    public void printAcademicMembers(String OutputFileName){
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(OutputFileName, true))){
            writer.write("----------------------------------------");
            writer.newLine();
            writer.write(String.format("%" + 28 + "s", "Academic Members"));
            writer.newLine();
            writer.write("----------------------------------------");
            writer.newLine();
            Map<String, Person> sortedMap = new TreeMap<>(persons);
            for (Person person : sortedMap.values()) {
                if(person instanceof AcademicMember){
                    writer.write(person.toString());
                    writer.newLine();
            }
        }
            writer.write("----------------------------------------");
            writer.newLine();
            writer.newLine();
        }  catch (IOException e) {
            e.printStackTrace();
        }
    }
    /**
     * Writes a formatted list of all students to the output file.
     *
     * @param OutputFileName the path to the output file
     */
    public void printStudents(String OutputFileName){
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(OutputFileName, true))){
            writer.write("----------------------------------------");
            writer.newLine();
            writer.write(String.format("%" + 24 + "s", "STUDENTS"));
            writer.newLine();
            writer.write("----------------------------------------");
            writer.newLine();
            Map<String, Person> sortedMap = new TreeMap<>(persons);
            for (Person person : sortedMap.values()) {
                if(person instanceof Student){
                    writer.write(person.toString());
                    writer.newLine();
                }
            }
            writer.write("----------------------------------------");
            writer.newLine();
            writer.newLine();
        }  catch (IOException e) {
            e.printStackTrace();
        }
    }
    /**
     * Writes a formatted list of all departments, including their heads, to the output file.
     *
     * @param OutputFileName the path to the output file
     */
    public void printDepartments(String OutputFileName){
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(OutputFileName, true))){
            writer.write("---------------------------------------");
            writer.newLine();
            writer.write(String.format("%" + 25 + "s", "DEPARTMENTS"));
            writer.newLine();
            writer.write("---------------------------------------");
            writer.newLine();
            Map<String, AcademicEntity> sortedMap = new TreeMap<>(academicEntities);
            for (AcademicEntity academicEntity : sortedMap.values()) {
                if(academicEntity instanceof Department){
                    writer.write(academicEntity.toString());
                    writer.newLine();
                }
            }
            writer.write("----------------------------------------");
            writer.newLine();
            writer.newLine();
        }  catch (IOException e) {
            e.printStackTrace();
        }
    }
    /**
     * Writes a formatted list of all programs, including associated course codes, to the output file.
     *
     * @param OutputFileName the path to the output file
     */
    public void printPrograms(String OutputFileName){
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(OutputFileName, true))){
            writer.write("--------------------------------------");
            writer.newLine();
            writer.write(String.format("%" + 24 + "s", "PROGRAMS"));
            writer.newLine();
            writer.write("---------------------------------------");
            writer.newLine();
            Map<String, AcademicEntity> sortedMap = new TreeMap<>(academicEntities);
            for (AcademicEntity academicEntity :sortedMap.values()) {
                if(academicEntity instanceof Program){
                    writer.write(academicEntity.toString());
                    writer.newLine();
                }
            }
            writer.write("----------------------------------------");
            writer.newLine();
            writer.newLine();
        }  catch (IOException e) {
            e.printStackTrace();
        }
    }
    /**
     * Writes a formatted list of all courses to the output file.
     *
     * @param OutputFileName the path to the output file
     */
    public void printCourses(String OutputFileName){
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(OutputFileName, true))){
            writer.write("---------------------------------------");
            writer.newLine();
            writer.write(String.format("%" + 23 + "s", "COURSES"));
            writer.newLine();
            writer.write("---------------------------------------");
            writer.newLine();
            Map<String, AcademicEntity> sortedMap = new TreeMap<>(academicEntities);
            for (AcademicEntity academicEntity : sortedMap.values()) {
                if(academicEntity instanceof Course){
                    writer.write(academicEntity.toString());
                    writer.newLine();
                }
            }
            writer.write("----------------------------------------");
            writer.newLine();
            writer.newLine();
        }  catch (IOException e) {
            e.printStackTrace();
        }
    }
    /**
     * Writes detailed course reports including enrolled students, grade distribution,
     * and instructor info for each course to the output file.
     *
     * @param OutputFileName the path to the output file
     */
    public void printCourseReport(String OutputFileName){
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(OutputFileName, true))){
            writer.write("----------------------------------------");
            writer.newLine();
            writer.write(String.format("%" + 27 + "s", "COURSE REPORTS"));
            writer.newLine();
            Map<String, AcademicEntity> sortedMap = new TreeMap<>(academicEntities);
            int count = 0;
            for (AcademicEntity academicEntity : sortedMap.values()) {
                if(academicEntity instanceof Course){
                    writer.write("----------------------------------------");
                    writer.newLine();
                    if(count > 0) {
                        writer.newLine();
                    }
                    ((Course) academicEntity).getReport(writer);
                    writer.newLine();
                    count++;
                }
            }
            writer.newLine();
            writer.write("----------------------------------------");
            writer.newLine();
            writer.newLine();

        }  catch (IOException e) {
            e.printStackTrace();
        }
    }
    /**
     * Writes detailed student reports including completed and enrolled courses and grades.
     *
     * @param OutputFileName the path to the output file
     */
    public void printStudentReport(String OutputFileName){
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(OutputFileName, true))){
            writer.write("----------------------------------------");
            writer.newLine();
            writer.write(String.format("%" + 27 + "s", "STUDENT REPORTS"));
            Map<String, Person> sortedMap = new TreeMap<>(persons);
            writer.newLine();
            int count = 0;
            for (Person person : sortedMap.values()) {
                if(person instanceof Student){
                    writer.write("----------------------------------------");
                    writer.newLine();
                    if(count > 0) {
                        writer.newLine();
                    }
                    ((Student) person).getReport(writer);
                    count++;
                }
            }
            writer.newLine();
            writer.write("----------------------------------------");
        }  catch (IOException e) {
            e.printStackTrace();
        }
    }
}
