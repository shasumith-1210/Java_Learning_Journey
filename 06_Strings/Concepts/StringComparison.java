// Topic - 4 : String Comparison

/*
 * STRING COMPARISON
 *
 * Strings can be compared by content or lexicographical order.
 * Use equals() for content comparison and == for reference comparison.
 */

public class StringComparison {
    public static void main(String[] args) {
        String first = "Java";
        String second = new String("Java");
        String third = "java";

        // Content and Reference Comparison
        System.out.println("equals() : " + first.equals(second));
        System.out.println("equalsIgnoreCase() : " + first.equalsIgnoreCase(third));
        System.out.println("== : " + (first == second));

        // Lexicographical Comparison
        System.out.println("compareTo() : " + first.compareTo("Python"));
        System.out.println("compareToIgnoreCase() : " + first.compareToIgnoreCase(third));

        // Comparing with Other Character Sequences
        System.out.println("contentEquals() : " + first.contentEquals(new StringBuilder("Java")));
        System.out.println("regionMatches() : " + first.regionMatches(true, 0, third, 0, 4));
    }
}
