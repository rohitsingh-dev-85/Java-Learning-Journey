class InsufficientScoreException extends Exception {
    public InsufficientScoreException(String message) {
        super(message);
    }
}

public class CustomExceptionDemo {
    public static void validateEligibility(int score) throws InsufficientScoreException {
        if (score < 40) {
            throw new InsufficientScoreException("Score " + score + " is below passing threshold (40).");
        }
        System.out.println("Eligible with score: " + score);
    }

    public static void main(String[] args) {
        try {
            validateEligibility(75);
            validateEligibility(32);
        } catch (InsufficientScoreException e) {
            System.out.println("Caught custom exception: " + e.getMessage());
        } finally {
            System.out.println("Validation check finished.");
        }
    }
}
