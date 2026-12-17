// Topic - 4 : Multiple Catch Blocks
/*
 * MULTIPLE CATCH BLOCKS
 * Multiple catch blocks handle different exception types.
 * Specific exception types must appear before general types.
 */
public class MultipleCatchBlocks {
    public static void main(String[] args) {
        String value = "abc";
        try {
            int number = Integer.parseInt(value);
            System.out.println(100 / number);
        } catch (NumberFormatException e) {
            System.out.println("Input is not a valid integer.");
        } catch (ArithmeticException e) {
            System.out.println("Division by zero.");
        } catch (Exception e) {
            System.out.println("Unexpected error: " + e.getMessage());
        }
    }
}
