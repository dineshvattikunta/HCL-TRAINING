import java.util.Arrays;
import java.util.List;
import java.util.function.*;

// Functional Programming: lambdas, Predicate, Function, Consumer, Supplier, method references

class FunctionalProgramming {

    // Custom functional interface (only one abstract method)
    @FunctionalInterface
    interface MathOp {
        int apply(int a, int b);
    }

    static String toUpper(String s) {
        return s.toUpperCase();
    }

    public static void main(String[] args) {
        // Lambda expression
        MathOp multiply = (a, b) -> a * b;
        System.out.println("Multiply 6 * 7 = " + multiply.apply(6, 7));

        // Predicate: takes input, returns boolean (used for conditions)
        Predicate<Integer> isEven = n -> n % 2 == 0;
        Predicate<Integer> gtTen = n -> n > 10;
        System.out.println("14 is even and > 10: " + isEven.and(gtTen).test(14));

        // Function: takes input T, returns output R (used for converting/mapping)
        Function<String, Integer> getLength = s -> s.length();
        System.out.println("Length of 'Java': " + getLength.apply("Java"));

        // Consumer: takes input, returns nothing (used for printing/saving)
        Consumer<String> greet = msg -> System.out.println("Hello, " + msg);
        greet.accept("Developer");

        // Supplier: takes no input, returns a value
        Supplier<Double> randomNum = () -> Math.random();
        System.out.println("Random number: " + randomNum.get());

        // Method reference (shorthand for calling an existing method)
        List<String> tools = Arrays.asList("java", "spring", "docker");
        tools.stream()
             .map(FunctionalProgramming::toUpper) // static method reference
             .forEach(System.out::println);       // instance method reference
    }
}
