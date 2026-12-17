// Topic - 12 : Nested Try Blocks
/*
 * NESTED TRY BLOCKS
 * A try block can contain another try-catch structure.
 */
public class NestedTryBlocks {
    public static void main(String[] args) {
        try {
            int[] values = {10, 20};
            try {
                System.out.println(values[4]);
            } catch (ArrayIndexOutOfBoundsException e) {
                System.out.println("Invalid array position.");
            }
            System.out.println(10 / 0);
        } catch (ArithmeticException e) {
            System.out.println("Arithmetic problem.");
        }
    }
}
