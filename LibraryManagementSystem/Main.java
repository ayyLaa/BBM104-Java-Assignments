import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.time.format.DateTimeFormatter;

/**
 * Main class for reading input files, processing commands,
 * and managing the borrowing system.
 */
public class Main {
    /**
     * Reads a text file and stores each line as a String array, splitting by commas.
     *
     * @param fileName The name of the input file to read.
     * @return A list of String arrays, where each array represents a line from the file.
     */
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
     * Main method responsible for reading files, creating user and item objects and processing commands.
     *
     * @param args Command-line arguments (items, users, commands, output files)
     */
    public static void main(String[] args) {
        List<String[]> users = readTxt(args[1]);
        List<String[]> items = readTxt(args[0]);
        List<String[]> commands = readTxt(args[2]);
        String outputFile = args[3];

        // Lists to store User and Items objects
        List<User> user = new ArrayList<>();
        List<LibraryItem> item = new ArrayList<>();

        //Parse users from the file and create User objects
        for (int i=0; i<users.size(); i++) {
            String typeOfUser = users.get(i)[0];

            // Create and initialize a Student object
            if (typeOfUser.equals("S")) {
                Student student = new Student();
                student.setName(users.get(i)[1]);
                student.setId(Integer.parseInt(users.get(i)[2]));
                student.setPhoneNumber(users.get(i)[3]);
                student.setDepartment(users.get(i)[4]);
                student.setFaculty(users.get(i)[5]);
                student.setGrade(Integer.parseInt(users.get(i)[6]));
                user.add(student);
            }
            // Create and initialize an Academic staff object
            else if (typeOfUser.equals("A")) {
                AcademicStaff academicStaff = new AcademicStaff();
                academicStaff.setName(users.get(i)[1]);
                academicStaff.setId(Integer.parseInt(users.get(i)[2]));
                academicStaff.setPhoneNumber(users.get(i)[3]);
                academicStaff.setDepartment(users.get(i)[4]);
                academicStaff.setFaculty(users.get(i)[5]);
                academicStaff.setTitle(users.get(i)[6]);
                user.add(academicStaff);
            }
            // Create and initialize a guest object
            else{
                Guest guest = new Guest();
                guest.setName(users.get(i)[1]);
                guest.setId(Integer.parseInt(users.get(i)[2]));
                guest.setPhoneNumber(users.get(i)[3]);
                guest.setOccupation(users.get(i)[4]);
                user.add(guest);
            }
        }

        // Parse items from the file and create Item objects
        for (int j=0; j<items.size(); j++) {
            String typeOfItem = items.get(j)[0];

            // Create and initialize a book object
            if (typeOfItem.equals("B")) {
                Book book = new Book();
                book.setId(Integer.parseInt(items.get(j)[1]));
                book.setName(items.get(j)[2]);
                book.setAuthor(items.get(j)[3]);
                book.setGenre(items.get(j)[4]);
                book.setType(items.get(j)[5]);
                item.add(book);
            }
            // Create and initialize a magazine object
            else if (typeOfItem.equals("M")) {
                Magazine magazine = new Magazine();
                magazine.setId(Integer.parseInt(items.get(j)[1]));
                magazine.setName(items.get(j)[2]);
                magazine.setPublisher(items.get(j)[3]);
                magazine.setCategory(items.get(j)[4]);
                magazine.setType(items.get(j)[5]);
                item.add(magazine);
            }
            // Create and initialize a DVD object
            else {
                DVD dvd = new DVD();
                dvd.setId(Integer.parseInt(items.get(j)[1]));
                dvd.setName(items.get(j)[2]);
                dvd.setDirector(items.get(j)[3]);
                dvd.setCategory(items.get(j)[4]);
                dvd.setRuntime(items.get(j)[5]);
                dvd.setType(items.get(j)[6]);
                item.add(dvd);
            }
        }
        // Create a LibraryManagementSystem object with parsed users and items
        LibraryManagementSystem librarySystem = new LibraryManagementSystem(user, item);
        // Processing commands
        for (int i=0; i<commands.size(); i++) {
            String[] commandLine = commands.get(i);
            String command = commandLine[0];

            if (command.equals("borrow")) {
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
                LocalDate borrowDate = LocalDate.parse(commandLine[3], formatter);
                librarySystem.borrowItems(Integer.parseInt(commandLine[1]), Integer.parseInt(commandLine[2]), outputFile, borrowDate);
            }
            else if (command.equals("return")) {
                librarySystem.returnItems(Integer.parseInt(commandLine[1]), Integer.parseInt(commandLine[2]), outputFile);
            }
            else if (command.equals("pay")){
                librarySystem.pay(Integer.parseInt(commandLine[1]), outputFile);
            }
            else if (command.equals("displayUsers")){
               librarySystem.displayUser(outputFile);
            }
            else{
                librarySystem.displayItem(outputFile);
            }
        }
    }
}
