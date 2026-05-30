import java.io.*;

public class FileHandlingUtility {

    public static void main(String[] args) {

        String fileName = "sample.txt";

        try {

            // WRITE DATA TO FILE
            FileWriter writer = new FileWriter(fileName);
            writer.write("Welcome to CODTECH Internship.\n");
            writer.write("This is a File Handling Utility Program.\n");
            writer.close();

            System.out.println("Data written successfully.\n");

            // READ DATA FROM FILE
            System.out.println("Reading File:");

            BufferedReader reader =
                    new BufferedReader(new FileReader(fileName));

            String line;

            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }

            reader.close();

            // MODIFY FILE (APPEND DATA)
            FileWriter modify =
                    new FileWriter(fileName, true);

            modify.write("File modified successfully.\n");
            modify.close();

            System.out.println("\nFile modified.\n");

            // READ AGAIN AFTER MODIFICATION
            System.out.println("Updated File Content:");

            BufferedReader updatedReader =
                    new BufferedReader(new FileReader(fileName));

            while ((line = updatedReader.readLine()) != null) {
                System.out.println(line);
            }

            updatedReader.close();

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}