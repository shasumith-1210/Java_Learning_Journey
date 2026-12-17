// Topic - 11 : Exception Propagation
/*
 * EXCEPTION PROPAGATION
 * An exception can travel up the call stack until a matching handler is found.
 */
public class ExceptionPropagation {
    static void thirdMethod() {
        int result = 10 / 0;
    }

    static void secondMethod() {
        thirdMethod();
    }

    static void firstMethod() {
        secondMethod();
    }

    public static void main(String[] args) {
        try {
            firstMethod();
        } catch (ArithmeticException e) {
            System.out.println("Handled in main: " + e);
        }
    }
}
