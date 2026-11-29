// Java 9 to 21 Features: var, switch expressions, text blocks, records, sealed classes, pattern matching

class Java9To21Features {

    // Sealed interface restricts which classes can implement it (Java 17)
    sealed interface Payment permits CardPayment, UpiPayment {}

    // Records are short immutable data classes with auto constructor & getters (Java 16)
    record CardPayment(String cardLast4, double amount) implements Payment {}
    record UpiPayment(String upiId, double amount) implements Payment {}

    // Pattern matching inside switch (Java 21)
    static String getPaymentInfo(Payment p) {
        return switch (p) {
            case CardPayment c -> "Paid " + c.amount() + " by Card **" + c.cardLast4();
            case UpiPayment u  -> "Paid " + u.amount() + " by UPI " + u.upiId();
        };
    }

    public static void main(String[] args) {
        // var keyword infers local variable type automatically (Java 10)
        var topic = "Modern Java Features";
        var version = 21;
        System.out.println(topic + " - Java " + version);

        // Switch expression returns a value without break statements (Java 14)
        var day = "SAT";
        String dayType = switch (day) {
            case "MON", "TUE", "WED", "THU", "FRI" -> "Weekday";
            case "SAT", "SUN" -> "Weekend";
            default -> "Unknown";
        };
        System.out.println(day + " is a " + dayType);

        // Text blocks for clean multi-line strings (Java 15)
        String json = """
                {
                  "course": "Java Full Stack",
                  "status": "Active"
                }
                """;
        System.out.println("Text block JSON:\n" + json);

        // Records + sealed interface + pattern matching switch
        Payment p1 = new CardPayment("1234", 500.0);
        Payment p2 = new UpiPayment("user@upi", 120.0);
        System.out.println(getPaymentInfo(p1));
        System.out.println(getPaymentInfo(p2));

        // Pattern matching for instanceof (Java 16)
        Object obj = "Hello Java";
        if (obj instanceof String str && str.length() > 5) {
            System.out.println("String length: " + str.length());
        }
    }
}
