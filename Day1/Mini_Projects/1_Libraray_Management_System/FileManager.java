
import java.io.*;

class FileManager {

    // Save Library
    static void saveLibrary(Library library) {

        try {
            ObjectOutputStream out =
                    new ObjectOutputStream(
                            new FileOutputStream("library.dat"));

            out.writeObject(library);
            out.close();

            System.out.println("Data saved successfully!");

        } catch (IOException e) {
            System.out.println("Error saving data!");
        }
    }

    // Load Library
    static Library loadLibrary() {

        try {
            ObjectInputStream in =
                    new ObjectInputStream(
                            new FileInputStream("library.dat"));

            Library library = (Library) in.readObject();

            in.close();

            System.out.println("Data loaded successfully!");

            return library;

        } catch (Exception e) {
            System.out.println("Starting new library.");

            return new Library();
        }
    }

    // Export Issued Books Report
    static void exportReport(Library library) {

        try {
            BufferedWriter writer =
                    new BufferedWriter(
                            new FileWriter("report.txt"));

            writer.write("LIBRARY ISSUED BOOKS REPORT");
            writer.newLine();
            writer.write("---------------------------");
            writer.newLine();

            for (Member m : library.members.getAll()) {

                for (Book b : m.issuedBooks) {

                    writer.write("Member: " + m.name);
                    writer.newLine();

                    writer.write("Book: " + b.title);
                    writer.newLine();

                    writer.write("Author: " + b.author);
                    writer.newLine();

                    writer.write("---------------------------");
                    writer.newLine();
                }
            }

            writer.close();

            System.out.println("Report exported to report.txt!");

        } catch (IOException e) {
            System.out.println("Error creating report!");
        }
    }
}
