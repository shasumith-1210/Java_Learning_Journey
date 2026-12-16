// Topic - 7 : Chat Message Formatter

/*
 * CHAT MESSAGE FORMATTER
 *
 * This program cleans chat messages, formats usernames,
 * and detects a small set of blocked words.
 */

public class ChatMessageFormatter {
    public static void main(String[] args) {
        String username = "  aarav_k ";
        String message = "  hello team, the meeting starts in 10 minutes.  ";

        // Formatting User and Message
        username = username.strip().replace(" ", "_");
        message = message.strip();
        String formattedMessage = username.toUpperCase() + " : " + message;

        // Basic Word Filtering
        String lowerMessage = message.toLowerCase();
        boolean containsBlockedWord = lowerMessage.contains("spam") || lowerMessage.contains("scam");

        // Displaying the Formatted Message
        System.out.println(formattedMessage);
        System.out.println("Contains Blocked Word : " + containsBlockedWord);
    }
}
