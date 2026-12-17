// Topic - 3 : File Reader with Resource Handling
/*
 * FILE READER WITH RESOURCE HANDLING
 * Read a text file and close its resources automatically.
 */
import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class FileReaderWithResourceHandling {
    public static void main(String[] args) {
        Path path = Path.of("notes.txt");
        try (BufferedReader reader = Files.newBufferedReader(path)) {
            String line;
            while ((line = reader.readLine()) != null) System.out.println(line);
        } catch (IOException e) {
            System.out.println("File operation failed: " + e.getMessage());
        }
    }
}
