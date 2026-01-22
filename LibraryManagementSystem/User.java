import java.io.BufferedWriter;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.*;
import java.io.FileWriter;
import java.io.IOException;

/**
 * A Users class that represents user of the library.
 * Stores the information about the user.
 * Has method to display the details of user.
 * Has methods to borrow and return items, method to pay penalty and method to check overdue.
 */
public class User {
    private int id;
    private String name;
    private String phoneNumber;
    private Map<LibraryItem, LocalDate> itemsBorrowed = new HashMap<>();
    private int penalty=0;
    private int maxItems;
    private List<String> restrictions = new ArrayList<>();
    private int overdueDays;

    public User(){}

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public int getPenalty() {
        return penalty;
    }

    public void setPenalty(int penalty) {
        this.penalty = penalty;
    }

    public Map<LibraryItem, LocalDate> getItemsBorrowed() {
        return itemsBorrowed;
    }

    public int getMaxItems() {
        return maxItems;
    }

    public List<String> getRestrictions() {
        return restrictions;
    }

    public int getOverdueDays() {
        return overdueDays;
    }

    /**
     * Allows users to borrow an item if they meet the conditions.
     * Checks for penalties, borrowing limits, item availability, and restrictions before borrowing.
     * Writes results of borrowing to an output file.
     *
     * @param item The item that user wants to borrow.
     * @param borrowDate The date on which the item is borrowed.
     * @param outputFile The file where the information will be written.
     */
    public void borrowItem(LibraryItem item, List<User> users, String outputFile, LocalDate borrowDate) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(outputFile, true))){
            if (getPenalty() >= 6) {
                writer.write(name + " cannot borrow " + item.getName() + ", you must first pay the penalty amount! 6$");
                writer.newLine();
                return;
            }
            if (getItemsBorrowed().size() >= getMaxItems()) {
                writer.write(name + " cannot borrow " + item.getName() + ", since the borrow limit has been reached!");
                writer.newLine();
                return;
            }
            // Loop through all users to see if item is available or already borrowed
            for (User user : users) {
                if (user.getItemsBorrowed().containsKey(item)) {
                    writer.write(name + " cannot borrow " + item.getName() + ", it is not available!");
                    writer.newLine();
                    return;
                }

            }

            if (getRestrictions().contains(item.getType())) {
                writer.write(this.name + " cannot borrow " + item.getType() + " item!");
                writer.newLine();
                return;
            }
            itemsBorrowed.put(item, borrowDate);
            writer.write(name + " successfully borrowed! " + item.getName());
            writer.newLine();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Removes the item from the borrowed items list.
     * Writes results to an output file.
     *
     * @param item The item that will be returned.
     * @param outputFile An output file where the information about return operation will be written.
     */
    public void returnItem(LibraryItem item, String outputFile) {
        try(BufferedWriter writer = new BufferedWriter(new FileWriter(outputFile, true))) {
            itemsBorrowed.remove(item);
            writer.write(name + " successfully returned " + item.getName());
            writer.newLine();
        } catch (IOException e){
            e.printStackTrace();
        }
    }

    /**
     * Allows users to pay penalty.
     *
     * @param outputFile An output file where the information about paid penalty will be written.
     */
    public void payPenalty(String outputFile) {
        try(BufferedWriter writer = new BufferedWriter(new FileWriter(outputFile, true))){
            setPenalty(0);
            writer.write(name + " has paid penalty");
            writer.newLine();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Checks if any borrowed items are overdue.
     * Returns item automatically and applies penalty if the item is overdue.
     */
    public void checkPenalty(){
        // Loop over all items
        List<LibraryItem> overdueItems = new ArrayList<>();
        for (LibraryItem i : getItemsBorrowed().keySet()) {
            // Check if the overdue date is exceeded
            LocalDate borrowDate = getItemsBorrowed().get(i);
            LocalDate currentDate = LocalDate.now();
            if (ChronoUnit.DAYS.between(borrowDate, currentDate) + 1 >= getOverdueDays()) {
                setPenalty(getPenalty() + 2);
                // Store all overdue items
                overdueItems.add(i);
            }
        }
        // Return overdue items
        for (LibraryItem item : overdueItems) {
            getItemsBorrowed().remove(item);
        }
    }

    /**
     * Writes information about the users to an output file.
     *
     * @param outputFile The file where the information will be written.
     */
    public void displayUsers(String outputFile){
        try(BufferedWriter writer = new BufferedWriter(new FileWriter(outputFile, true))){
            writer.newLine();
            writer.newLine();
            writer.write("------ User Information for " + getId() + " ------");
            writer.newLine();
            writer.write("Name: " + getName());
            writer.write(" Phone: " + getPhoneNumber());
            writer.newLine();
        } catch (IOException e){
            e.printStackTrace();
        }
    }
}

/**
 * A Student class that extends from Users.
 * Represents a student type of user.
 * Adds specific information about student.
 */
class Student extends User {
    private String faculty;
    private String department;
    private int grade;

    public Student(){
        super();
    }

    public String getFaculty() {
        return faculty;
    }

    public String getDepartment() {
        return department;
    }

    public int getGrade() {
        return grade;
    }

    public void setGrade(int grade) {
        this.grade = grade;
    }

    public void setFaculty(String faculty) {
        this.faculty = faculty;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    /**
     * Returns the max number of items that student can borrow.
     *
     * @return 5 the max number of items that student can borrow.
     */
    @Override
    public int getMaxItems() {
        return 5;
    }

    /**
     * Returns the max number of days a student can borrow an item.
     *
     * @return 30, the borrowing period for student.
     */
    @Override
    public int getOverdueDays() {return 30;}

    /**
     * Returns a list of items that student can not borrow
     *
     * @return A list of restricted items types.
     */
    @Override
    public List<String> getRestrictions() {
        return Collections.singletonList("reference");
    }

    /**
     * Extends the displayUsers method including additional information about student.
     * Displays information about user and writes it to an output file.
     *
     * @param outputFile The file where the information will be written.
     */
    @Override
    public void displayUsers(String outputFile){
        try(BufferedWriter writer = new BufferedWriter(new FileWriter(outputFile, true)))
        {
            super.displayUsers(outputFile);
            writer.write("Faculty: " + getFaculty());
            writer.write(" Department: " + getDepartment());
            writer.write(" Grade: " + getGrade() + "th");
            if(getPenalty() != 0){
                writer.newLine();
                writer.write("Penalty: " + getPenalty() + "$");
            }
        }catch (IOException e){
            e.printStackTrace();
        }
    }
}

/**
 * An Academic Staff class that extends from Users.
 * Represents an academic staff type of user.
 * Adds specific information about academic staff.
 */
class AcademicStaff extends User {
    private String faculty;
    private String department;
    private String title;

    public AcademicStaff(){
        super();
    }

    public String getFaculty() {
        return faculty;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public void setFaculty(String faculty) {
        this.faculty = faculty;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    /**
     * Returns the max number of items that academic staff can borrow.
     *
     * @return 3 the max number of items that academic staff can borrow.
     */
    @Override
    public int getMaxItems() {
        return 3;
    }

    /**
     * Returns the max number of days academic staff can borrow an item.
     *
     * @return 15, the borrowing period for student.
     */
    @Override
    public int getOverdueDays() {return 15;}

    /**
     * Extends the displayUsers method including additional information about academic staff.
     * Displays information about user and writes it to an output file.
     *
     * @param outputFile The file where the information will be written.
     */
    @Override
    public void displayUsers(String outputFile){
        try(BufferedWriter writer = new BufferedWriter(new FileWriter(outputFile, true))){
            writer.newLine();
            writer.newLine();
            writer.write("------ User Information for " + getId() + " ------");
            writer.newLine();
            writer.write("Name: " + getTitle() + " " + getName() + " Phone: " + getPhoneNumber());
            writer.newLine();
            writer.write("Faculty: " + getFaculty());
            writer.write(" Department: " + getDepartment());
            if(getPenalty() != 0){
                writer.newLine();
                writer.write("Penalty: " + getPenalty() + "$");
            }
        }catch (IOException e){
            e.printStackTrace();
        }
    }
}

/**
 * A Guest class that extends from Users.
 * Represents a guest type of user.
 * Adds specific information about guest.
 */
class Guest extends User {
    private String occupation;

    public Guest(){
        super();
    }

    public String getOccupation() {
        return occupation;
    }

    public void setOccupation(String occupation) {
        this.occupation = occupation;
    }

    /**
     * Returns the max number of items that guest can borrow.
     *
     * @return 1 the max number of items that guest can borrow.
     */
    @Override
    public int getMaxItems() {
        return 1;
    }

    /**
     * Returns the max number of days guest can borrow an item.
     *
     * @return 7, the borrowing period for student.
     */
    @Override
    public int getOverdueDays() {return 7;}

    /**
     * Returns a list of items that guest can not borrow
     *
     * @return A list of restricted items types.
     */
    @Override
    public List<String> getRestrictions() {
        List<String> restrictions = new ArrayList<>();
        restrictions.add("rare");
        restrictions.add("limited");
        return restrictions;
    }

    /**
     * Extends the displayUsers method including additional information about guest.
     * Displays information about user and writes it to an output file.
     *
     * @param outputFile The file where the information will be written.
     */
    @Override
    public void displayUsers(String outputFile){
        try(BufferedWriter writer = new BufferedWriter(new FileWriter(outputFile, true))){
            super.displayUsers(outputFile);
            writer.write("Occupation: " + getOccupation());
            if(getPenalty() != 0){
                writer.newLine();
                writer.write("Penalty: " + getPenalty() + "$");
            }
        }catch (IOException e){
            e.printStackTrace();
        }
    }
}

