// Topic - 13 : Common String Mistakes

/*
 * COMMON STRING MISTAKES
 *
 * This program demonstrates frequent mistakes involving String
 * comparison, immutability, indexes, and null references.
 */

public class CommonMistakes {
    public static void main(String[] args) {
        String first = new String("Java");
        String second = new String("Java");

        // Comparing String References and Contents
        System.out.println("Reference comparison : " + (first == second));
        System.out.println("Content comparison : " + first.equals(second));

        // Remembering String Immutability
        String language = "Java";
        language.concat(" Programming");
        System.out.println("Unchanged String : " + language);
        language = language.concat(" Programming");
        System.out.println("Reassigned String : " + language);

        // Avoiding Invalid Index Access
        if (!language.isEmpty()) {
            System.out.println("First Character : " + language.charAt(0));
        }

        // Safe Null Comparison
        String input = null;
        System.out.println("Safe comparison : " + "Java".equals(input));
    }
}
