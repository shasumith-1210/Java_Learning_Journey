// Topic - 9 : Website Address Inspector

/*
 * WEBSITE ADDRESS INSPECTOR
 *
 * This program separates basic parts of a URL-like website address.
 * It demonstrates searching and substring extraction, not full URL parsing.
 */

public class WebsiteAddressInspector {
    public static void main(String[] args) {
        String address = "https://www.example.com/products?id=25";

        // Finding the Protocol
        int protocolEnd = address.indexOf("://");
        String protocol = protocolEnd >= 0 ? address.substring(0, protocolEnd) : "Not specified";

        // Finding the Host
        int hostStart = protocolEnd >= 0 ? protocolEnd + 3 : 0;
        int hostEnd = address.indexOf('/', hostStart);
        if (hostEnd < 0) {
            hostEnd = address.indexOf('?', hostStart);
        }
        if (hostEnd < 0) {
            hostEnd = address.length();
        }
        String host = address.substring(hostStart, hostEnd);

        // Displaying Address Details
        System.out.println("Protocol : " + protocol);
        System.out.println("Host : " + host);
        System.out.println("Contains Secure Protocol : " + protocol.equals("https"));
        System.out.println("Full Address : " + address);
    }
}
