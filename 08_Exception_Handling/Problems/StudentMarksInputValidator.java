// Topic - 2 : Student Marks Input Validator
/*
 * STUDENT MARKS INPUT VALIDATOR
 * Parse marks and ensure that each mark is between 0 and 100.
 */
public class StudentMarksInputValidator {
    public static void main(String[] args) {
        String[] inputs = {"85", "102", "abc", "0"};
        for (String input : inputs) {
            try {
                int mark = Integer.parseInt(input);
                if (mark < 0 || mark > 100) throw new IllegalArgumentException("Marks must be 0-100.");
                System.out.println(input + " -> Valid");
            } catch (NumberFormatException e) {
                System.out.println(input + " -> Enter a whole number.");
            } catch (IllegalArgumentException e) {
                System.out.println(input + " -> " + e.getMessage());
            }
        }
    }
}
