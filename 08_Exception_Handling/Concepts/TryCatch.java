// Topic - 3 : Try-Catch
/*
 * TRY-CATCH
 * A try block contains risky code; catch handles a matching exception.
 */
public class TryCatch {
    public static void main(String[] args) {
        int[] numbers = {10, 20, 30};
        try {
            System.out.println(numbers[5]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Invalid array index.");
        }
    }
}
