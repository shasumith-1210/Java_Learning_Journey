// Topic - 13 : Multi-Catch
/*
 * MULTI-CATCH
 * One catch block can handle unrelated exception types using |.
 */
public class MultiCatch {
    public static void main(String[] args) {
        String input = args.length > 0 ? args[0] : "0";
        try {
            int number = Integer.parseInt(input);
            System.out.println(100 / number);
        } catch (NumberFormatException | ArithmeticException e) {
            System.out.println("Invalid input or arithmetic operation: " + e.getMessage());
        }
    }
}
