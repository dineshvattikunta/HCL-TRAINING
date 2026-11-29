import java.util.Arrays;

// Language Fundamentals: data types, variables, constants, arrays, operators, casting

class LanguageFundamentals {
    public static void main(String[] args) {
        // Primitive data types
        byte b = 100;
        short s = 2000;
        int age = 22;
        long population = 8000000000L;
        float price = 19.99f;
        double piValue = 3.14159;
        char grade = 'A';
        boolean passed = true;

        System.out.println("Age: " + age + ", Grade: " + grade + ", Passed: " + passed);
        System.out.println("Byte: " + b + ", Short: " + s + ", Long: " + population);
        System.out.println("Float: " + price + ", Double: " + piValue);

        // Variables can change, final constants cannot change
        int score = 80;
        score = 90;
        final int MAX_SCORE = 100;
        System.out.println("Score: " + score + " / " + MAX_SCORE);

        // Arrays
        int[] marks = {85, 90, 78};
        System.out.println("Marks array: " + Arrays.toString(marks));

        // Operators
        int a = 15, c = 4;
        System.out.println("Add: " + (a + c) + ", Remainder: " + (a % c));
        System.out.println("Greater check: " + (a > c));
        System.out.println("Logical AND: " + (a > 10 && c < 5));
        String result = (score >= 50) ? "Pass" : "Fail";
        System.out.println("Ternary result: " + result);

        // Type casting
        // Widening (automatic): smaller type to larger type
        int num = 50;
        double d = num;
        System.out.println("Widening int to double: " + d);

        // Narrowing (manual): larger type to smaller type
        double amount = 99.75;
        int whole = (int) amount;
        System.out.println("Narrowing double to int: " + whole);
    }
}
