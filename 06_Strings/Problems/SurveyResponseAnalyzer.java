// Topic - 10 : Survey Response Analyzer

/*
 * SURVEY RESPONSE ANALYZER
 *
 * This program cleans survey responses and counts positive,
 * negative, and neutral feedback using simple keyword checks.
 */

public class SurveyResponseAnalyzer {
    public static void main(String[] args) {
        String[] responses = {
            "  The service was excellent  ",
            "Delivery was slow",
            "The product is okay",
            "Excellent support and quick delivery",
            "Not happy with the quality"
        };

        int positive = 0;
        int negative = 0;
        int neutral = 0;

        // Cleaning and Classifying Responses
        for (String response : responses) {
            String cleaned = response.strip().toLowerCase();

            if (cleaned.contains("excellent") || cleaned.contains("quick") || cleaned.contains("great")) {
                positive++;
            } else if (cleaned.contains("slow") || cleaned.contains("not happy") || cleaned.contains("poor")) {
                negative++;
            } else {
                neutral++;
            }
        }

        // Displaying Survey Summary
        System.out.println("Positive Responses : " + positive);
        System.out.println("Negative Responses : " + negative);
        System.out.println("Neutral Responses : " + neutral);
        System.out.println("Total Responses : " + responses.length);
    }
}
