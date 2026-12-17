// Topic - 9 : API Request Simulator
/*
 * API REQUEST SIMULATOR
 * Convert simulated HTTP error responses into meaningful exceptions.
 */
class ApiException extends Exception {
    ApiException(String message) { super(message); }
}
public class ApiRequestSimulator {
    static void handleResponse(int status) throws ApiException {
        if (status == 404) throw new ApiException("Resource not found.");
        if (status == 503) throw new ApiException("Service temporarily unavailable.");
        if (status != 200) throw new ApiException("Unexpected response.");
        System.out.println("Request successful.");
    }

    public static void main(String[] args) {
        int[] responses = {200, 404, 503};
        for (int status : responses) {
            try {
                handleResponse(status);
            } catch (ApiException e) {
                System.out.println(status + ": " + e.getMessage());
            }
        }
    }
}
