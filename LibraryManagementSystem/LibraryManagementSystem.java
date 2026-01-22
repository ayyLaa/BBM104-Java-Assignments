import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.*;
import java.time.*;

/**
 * Manages the library system, including operations borrow, return, pay penalty,
 * check penalties and display user and item information.
 */
public class LibraryManagementSystem {
    private List<User> users;
    private List<LibraryItem> items;

    public LibraryManagementSystem(List<User> users, List<LibraryItem> items) {
        this.users = users;
        this.items = items;
    }

    /**
     * Checks overdue for all users and apply penalties.
     */
    public void checkPenalties(){
        for (User user : users) {
            user.checkPenalty();
        }
    }

    /**
     * Finds users by ID
     * @param id The ID of the user.
     * @return The user with the specified ID, or null if user is not found.
     */
    public User findUser(int id){
        for (User user : users) {
            if (user.getId() == id) {
                return user;
            }
        }
        return null;
    }

    /**
     * Finds item by ID.
     * @param id The ID of the item.
     * @return The item with the specified ID, or null if item is not found.
     */
    public LibraryItem findItem(int id){
        for (LibraryItem item : items) {
            if (item.getId() == id) {
                return item;
            }
        }
        return null;
    }

    /**
     * Allows user to borrow an item.
     * Checks overdue items to apply penalties.
     * @param userId The ID of the user borrowing the item.
     * @param itemId The ID of the item to be borrowed.
     * @param outputFile The file where the results will be written.
     * @param borrowDate The date when the item is borrowed.
     */
    public void borrowItems(int userId, int itemId, String outputFile, LocalDate borrowDate){
        checkPenalties();
        User user = findUser(userId);
        LibraryItem item = findItem(itemId);

        // If both user and item exist perform borrow operation
        if (user!= null && item != null) {
            user.borrowItem(item, users, outputFile, borrowDate);
        }
    }

    /**
     * Allows user to return an item.
     * @param userId The ID of the user that returns the item.
     * @param itemId The ID of the item that is being returned.
     * @param outputFile The file where the results are written.
     */
    public void returnItems(int userId, int itemId, String outputFile){
        User user = findUser(userId);
        LibraryItem item = findItem(itemId);

        // If both user and item exist perform return operation
        if(user != null && item != null) {
            user.returnItem(item, outputFile);
        }
    }

    /**
     * Allows user to pay penalty.
     * @param userId The ID of the user that is paying the penalty.
     * @param outputFile The file where the results are written.
     */
    public void pay(int userId, String outputFile){
        User user = findUser(userId);

        // If user exists perform pay operation
        if (user != null) {
            user.payPenalty(outputFile);
        }
    }

    /**
     * Sorts users by ID.
     * Displays information about users.
     * @param outputFile The file where results are written.
     */
    public void displayUser(String outputFile){
        users.sort(Comparator.comparingInt(User::getId));
        for (User user : users) {
            user.displayUsers(outputFile);
        }
        try(BufferedWriter writer = new BufferedWriter(new FileWriter(outputFile, true))){
                writer.newLine();
                writer.newLine();
            }
        catch (IOException e){
            e.printStackTrace();
        }
    }

    /**
     * Sorts items by ID.
     * Displays information about items.
     * @param outputFile The file where results are written.
     */
    public void displayItem(String outputFile){
        items.sort(Comparator.comparingInt(LibraryItem::getId));
        for (LibraryItem item : items) {
            item.displayItems(users, item, outputFile);
        }
    }
}
