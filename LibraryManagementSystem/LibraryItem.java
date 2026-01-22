import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Objects;

/**
 * An Items class that represents items that can be borrowed.
 * Stores the general information about the items such as ID, name and type.
 * Has a method to display item details.
 */
public class LibraryItem {
    private int id;
    private String name;
    private String type;

    public LibraryItem() {}

    public int getId() {
        return id;
    }

    public String getName(){
        return name;
    }

    public String getType(){
        return type;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setType(String type) {
        this.type = type;
    }

    /**
     * Writes information about the item to an output file.
     * Checks the status of the items and displays it.
     *
     * @param user The list of the users to check whether the item is borrowed by any of them.
     * @param item The item to display information about.
     * @param outputFile The file where the information will be written.
     */
    public void displayItems(List<User> user, LibraryItem item, String outputFile) {
        try(BufferedWriter writer = new BufferedWriter(new FileWriter(outputFile, true))) {
            writer.newLine();
            writer.write("------ Item Information for " + getId() + " ------");
            writer.newLine();
            writer.write("ID: " + getId());
            boolean isBorrowed = false;
            User userBorrowed = null;
            LocalDate borrowedDate = null;
            String formattedDate = null;
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
            writer.write(" Name: " + getName());
            // Check if the item is borrowed
            for (User u : user){
                if(u.getItemsBorrowed().containsKey(item)){
                    isBorrowed = true;
                    userBorrowed = u;
                    borrowedDate = u.getItemsBorrowed().get(item);
                    formattedDate = borrowedDate.format(formatter);
                    break;
                }
            }
            // Write item status
            if(isBorrowed){
                writer.write(" Status: Borrowed Borrowed Date: " + formattedDate + " Borrowed by: " + userBorrowed.getName());
            }
            else{
                writer.write(" Status: Available");
            }
        } catch (IOException e){
            e.printStackTrace();
        }
    }

    /**
     * Overrides the default equals method to compare Item objects by their unique ID.
     * This ensures that two Items with the same ID are considered equal.
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        LibraryItem item = (LibraryItem) obj;
        return this.getId() == item.getId();
    }

    /**
     * Overrides the default hashCode method to generate hash code based on item ID.
     * This complements the equals method, ensuring consistent behavior in hash-based collections,
     * where items with the same ID will be treated as identical keys.
     *
     */
    @Override
    public int hashCode() {
        return Objects.hash(getId());
    }
}

/**
 * A Book class that extends from the Items class.
 * Adds specific information about book.
 */
class Book extends LibraryItem {
    private String author;
    private String genre;

    public Book(){
        super();
    }

    public String getAuthor(){
        return author;
    }

    public String getGenre(){
        return genre;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    /**
     * Extends the displayItems method including specific information about book.
     * Writes book details to an output file.
     *
     * @param user The list of the users to check if the item is borrowed by any of them.
     * @param item The item to display information about.
     * @param outputFile The file where the information will be written.
     */
    @Override
    public void displayItems(List<User> user, LibraryItem item, String outputFile){
        super.displayItems(user, item, outputFile);
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(outputFile, true))){
            writer.newLine();
            writer.write("Author: " + getAuthor());
            writer.write(" Genre: " + getGenre());
            writer.newLine();
        } catch (IOException e){
            e.printStackTrace();
        }
    }
}

/**
 * A Magazine class that extends from the Items class.
 * Adds specific information about magazine.
 */
class Magazine extends LibraryItem {
    private String publisher;
    private String category;

    public Magazine(){
        super();
    }

    public String getPublisher(){
        return publisher;
    }

    public String getCategory(){
        return category;
    }

    public void setPublisher(String publisher) {
        this.publisher = publisher;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    /**
     * Extends the displayItems method including specific information about magazine.
     * Writes magazine details to an output file.
     *
     * @param user The list of the users to check if the item is borrowed by any of them.
     * @param item The item to display information about.
     * @param outputFile The file where the information will be written.
     */
    @Override
    public void displayItems(List<User> user, LibraryItem item, String outputFile){
        super.displayItems(user, item, outputFile);
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(outputFile, true))) {
            writer.newLine();
            writer.write("Publisher: " + getPublisher());
            writer.write(" Category: " + getCategory());
            writer.newLine();
        } catch(IOException e){
            e.printStackTrace();
        }
    }
}

/**
 * A DVD class that extends from the Items class.
 * Adds specific information about DVD.
 */
class DVD extends LibraryItem {
    private String director;
    private String category;
    private String runtime;

    public DVD(){
        super();
    }

    public String getDirector(){
        return director;
    }

    public String getCategory(){
        return category;
    }

    public String getRuntime(){
        return runtime;
    }

    public void setDirector(String director) {
        this.director = director;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setRuntime(String runtime) {
        this.runtime = runtime;
    }

    /**
     * Extends the displayItems method including specific information about DVD.
     * Writes DVD details  to an output file.
     *
     * @param user The list of the users to check if the item is borrowed by any of them.
     * @param item The item to display information about.
     * @param outputFile The file where the information will be written.
     */
    @Override
    public void displayItems(List<User> user, LibraryItem item, String outputFile){
        super.displayItems(user, item, outputFile);
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(outputFile, true))) {
            writer.newLine();
            writer.write("Director: " + getDirector());
            writer.write(" Category: " + getCategory());
            writer.write(" Runtime: " + getRuntime());
            writer.newLine();
        } catch (IOException e){
            e.printStackTrace();
        }
    }
}