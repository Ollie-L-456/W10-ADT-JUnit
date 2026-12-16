package impl;

/**
 * Record representing a pending request.
 * @param requestDetails a string with request details
 * @param urgency an int between 1 and 5 denoting urgency
 */
public record PendingRequest(String requestDetails, int urgency) {

    private static final int MOST_URGENT = 1;
    private static final int LEAST_URGENT = 5;

    /**
     * Compact constructor.
     */
    public PendingRequest {
        if (urgency < MOST_URGENT || urgency > LEAST_URGENT) {
            throw new IllegalArgumentException("Urgency must be between 1 and 5 inclusive");
        }
    }
}
