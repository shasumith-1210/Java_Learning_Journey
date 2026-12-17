// Topic - 7 : throws Keyword
/*
 * THROWS KEYWORD
 * throws declares checked exceptions that a method may pass to its caller.
 */
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class ThrowsKeyword {
    static String readFile(String fileName) throws IOException {
        return Files.readString(Path.of(fileName));
    }

    public static void main(String[] args) {
        try {
            System.out.println(readFile("sample.txt"));
        } catch (IOException e) {
            System.out.println("Unable to read file: " + e.getMessage());
        }
    }
}
