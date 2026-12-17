// Topic - 8 : Temperature Converter
/*
 * TEMPERATURE CONVERTER
 * Parse Celsius input, reject values below absolute zero, and convert to Fahrenheit.
 */
public class TemperatureConverter {
    public static void main(String[] args) {
        String input = args.length > 0 ? args[0] : "25";
        try {
            double celsius = Double.parseDouble(input);
            if (!Double.isFinite(celsius) || celsius < -273.15)
                throw new IllegalArgumentException("Temperature is below absolute zero or invalid.");
            double fahrenheit = (celsius * 9 / 5) + 32;
            System.out.println("Fahrenheit: " + fahrenheit);
        } catch (NumberFormatException e) {
            System.out.println("Enter a valid numeric temperature.");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
}
