// Topic - 8 : Checked and Unchecked Exceptions
/*
 * CHECKED AND UNCHECKED EXCEPTIONS
 * Checked exceptions are checked at compile time.
 * Runtime exceptions are unchecked.
 */
import java.io.IOException;

public class CheckedAndUncheckedExceptions {
    public static void main(String[] args) {
        try {
            throw new IOException("A checked exception example.");
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }

        try {
            Integer.parseInt("hello");
        } catch (NumberFormatException e) {
            System.out.println("An unchecked exception example.");
        }
    }
}
