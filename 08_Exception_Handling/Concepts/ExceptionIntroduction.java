// Topic - 1 : Exception Introduction
/*
 * EXCEPTION INTRODUCTION
 * An exception is an event that interrupts the normal flow of a program.
 */
public class ExceptionIntroduction {
    public static void main(String[] args) {
        try {
            int result = 10 / 0;
            System.out.println(result);
        } catch (ArithmeticException e) {
            System.out.println("Cannot divide by zero: " + e.getMessage());
        }
    }
}
