// Topic - 5 : Finally Block
/*
 * FINALLY BLOCK
 * The finally block normally executes whether an exception occurs or not.
 */
public class FinallyBlock {
    public static void main(String[] args) {
        try {
            System.out.println("Inside try block.");
            int result = 12 / 3;
            System.out.println("Result: " + result);
        } catch (ArithmeticException e) {
            System.out.println("Arithmetic error.");
        } finally {
            System.out.println("Cleanup code executed.");
        }
    }
}
