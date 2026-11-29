// Exception Handling: try-catch-finally, throw vs throws, checked vs unchecked, custom exceptions

class ExceptionHandling {

    // Custom checked exception (extends Exception)
    static class LowBalanceException extends Exception {
        public LowBalanceException(String msg) {
            super(msg);
        }
    }

    // Custom unchecked exception (extends RuntimeException)
    static class InvalidAmountException extends RuntimeException {
        public InvalidAmountException(String msg) {
            super(msg);
        }
    }

    static void withdraw(double balance, double amount) throws LowBalanceException {
        if (amount <= 0) {
            // throw creates and throws an exception object
            throw new InvalidAmountException("Amount must be greater than zero");
        }
        if (amount > balance) {
            throw new LowBalanceException("Not enough balance. Available: " + balance);
        }
        System.out.println("Withdrawn: " + amount + ", Remaining: " + (balance - amount));
    }

    public static void main(String[] args) {
        // Basic try-catch-finally for unchecked exception
        try {
            int result = 10 / 0;
            System.out.println(result);
        } catch (ArithmeticException e) {
            System.out.println("Error: Cannot divide by zero");
        } finally {
            System.out.println("Finally block always runs");
        }

        // Handling custom checked exception
        try {
            withdraw(500, 200);
            withdraw(500, 800); // throws LowBalanceException
        } catch (LowBalanceException e) {
            System.out.println("Caught custom exception: " + e.getMessage());
        }

        // Handling custom unchecked exception
        try {
            withdraw(500, -10);
        } catch (InvalidAmountException | LowBalanceException e) {
            System.out.println("Caught error: " + e.getMessage());
        }
    }
}
