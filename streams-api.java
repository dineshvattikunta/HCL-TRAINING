import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

// Streams API: stream creation, filter/map/sorted, Collectors, parallel streams

class StreamsAPI {

    static class Employee {
        String name;
        String dept;

        Employee(String name, String dept) {
            this.name = name;
            this.dept = dept;
        }

        String getName() { return name; }
        String getDept() { return dept; }
    }

    public static void main(String[] args) {
        // Basic stream pipeline: distinct -> filter -> map -> sort -> collect
        List<String> names = Arrays.asList("ananya", "rohit", "ankit", "meera", "rohit");
        List<String> result = names.stream()
                .distinct()
                .filter(n -> n.startsWith("a"))
                .map(String::toUpperCase)
                .sorted()
                .collect(Collectors.toList());
        System.out.println("Filtered names: " + result);

        // Numeric stream with sum
        int evenSquareSum = IntStream.rangeClosed(1, 6)
                .filter(n -> n % 2 == 0)
                .map(n -> n * n)
                .sum();
        System.out.println("Sum of even squares (1-6): " + evenSquareSum);

        // Grouping and joining with Collectors
        List<Employee> staff = Arrays.asList(
                new Employee("Kiran", "Backend"),
                new Employee("Priya", "Frontend"),
                new Employee("Suresh", "Backend")
        );

        Map<String, List<String>> grouped = staff.stream()
                .collect(Collectors.groupingBy(
                        Employee::getDept,
                        Collectors.mapping(Employee::getName, Collectors.toList())
                ));
        System.out.println("Grouped by department: " + grouped);

        String allNames = staff.stream()
                .map(Employee::getName)
                .collect(Collectors.joining(", "));
        System.out.println("All names: " + allNames);

        // Parallel stream (splits work across multiple CPU cores for large data)
        int parallelSum = IntStream.rangeClosed(1, 1000).parallel().sum();
        System.out.println("Parallel sum (1-1000): " + parallelSum);
    }
}
