package INTERNSHIP;
import java.io.*;
import java.util.Scanner;

public class NotesApp {
    private static final String FILE_NAME = "notes.txt";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("\n--- Notes App ---");
            System.out.println("1. Write a new note (overwrite)");
            System.out.println("2. Append a note");
            System.out.println("3. Read all notes");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter your note: ");
                    String newNote = scanner.nextLine();
                    writeToFile(newNote, false);
                    break;

                case 2:
                    System.out.print("Enter your note to append: ");
                    String appendNote = scanner.nextLine();
                    writeToFile(appendNote, true);
                    break;

                case 3:
                    readFromFile();
                    break;

                case 4:
                    running = false;
                    System.out.println("Exiting Notes App...");
                    break;

                default:
                    System.out.println("Invalid option. Try again.");
            }
        }

        scanner.close();
    }

    // Method to write to file
    public static void writeToFile(String note, boolean append) {
        try (FileWriter writer = new FileWriter(FILE_NAME, append)) {
            writer.write(note + "\n");
            System.out.println("Note saved successfully.");
        } catch (IOException e) {
            System.out.println("Error writing to file: " + e.getMessage());
        }
    }

    // Method to read from file
    public static void readFromFile() {
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            System.out.println("\n--- Notes Content ---");
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        } catch (FileNotFoundException e) {
            System.out.println("No notes found. Please write a note first.");
        } catch (IOException e) {
            System.out.println("Error reading from file: " + e.getMessage());
        }
    }
}
