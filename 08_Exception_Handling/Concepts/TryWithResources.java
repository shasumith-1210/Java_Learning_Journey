// Topic - 10 : Try-With-Resources
/*
 * TRY-WITH-RESOURCES
 * Resources declared in try-with-resources are closed automatically.
 */
import java.io.BufferedReader;
import java.io.IOException;
import java.io.StringReader;

public class TryWithResources {
    public static void main(String[] args) {
        try (BufferedReader reader = new BufferedReader(new StringReader("Java\\nExceptions"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            System.out.println("Reading error: " + e.getMessage());
        }
    }
}
