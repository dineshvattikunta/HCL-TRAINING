
import java.util.*;
import java.util.stream.Collectors;

class Employee {

    int id;
    String name;
    String department;
    double salary;

    Employee(int id, String name,
             String department, double salary) {

        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    @Override
    public String toString() {

        return "ID: " + id +
               ", Name: " + name +
               ", Department: " + department +
               ", Salary: " + salary;
    }
}

public class operations {

    public static void main(String[] args) {

        List<Employee> employees = Arrays.asList(
            new Employee(1, "Ravi", "IT", 50000),
            new Employee(2, "Raj", "HR", 30000),
            new Employee(3, "Kiran", "IT", 70000),
            new Employee(4, "Arjun", "Finance", 45000),
            new Employee(5, "Sai", "HR", 60000)
        );

        // FILTER
        employees.stream()
            .filter(e -> e.salary > 40000)
            .forEach(System.out::println);

        // MAP
        employees.stream()
            .map(e -> e.name.toUpperCase())
            .forEach(System.out::println);

        // SORTED
        employees.stream()
            .sorted(Comparator.comparingDouble((Employee e) -> e.salary).reversed())
            .forEach(System.out::println);

        // DISTINCT
        employees.stream()
            .map(e -> e.department)
            .distinct()
            .forEach(System.out::println);

        // PEEK
        employees.stream()
            .peek(e -> System.out.println(" processing of name: " + e.name))
            .forEach(System.out::println);

        // REDUCE
        double totalsalary = employees.stream()
            .map(e -> e.salary)
            .reduce(0.0, (a, b) -> a + b);

        System.out.println(totalsalary);

        // ALLMATCH
        boolean result = employees.stream()
            .allMatch(e -> e.salary > 6000);

        System.out.println(result);

        // COUNT
        long count = employees.stream()
            .filter(e -> e.salary > 40000)
            .count();

        System.out.println(count);

        // ANYMATCH
        boolean result1 = employees.stream()
            .anyMatch(e -> e.salary > 60000);

        System.out.println(result1);

        // FIND FIRST
        Optional<Employee> first = employees.stream()
            .filter(e -> e.salary > 40000)
            .findFirst();

        System.out.println(first);

        // FIND ANY
        Optional<Employee> any = employees.stream()
            .filter(e -> e.department.equals("IT"))
            .findAny();

        System.out.println(any);

        // TO ARRAY
        Object[] arr = employees.stream()
            .filter(e -> e.salary > 40000)
            .toArray();

        System.out.println(Arrays.toString(arr));

        // PARTITIONING BY
        Map<Boolean, List<Employee>> partition =
            employees.stream()
                .collect(Collectors.partitioningBy(e -> e.salary > 40000));

        System.out.println(partition);

        // GROUPING BY
        Map<String, List<Employee>> groups =
            employees.stream()
                .collect(Collectors.groupingBy(e -> e.department));

        System.out.println(groups);

        // NONE MATCH
        boolean result2 = employees.stream()
            .noneMatch(e -> e.salary < 10000);

        System.out.println(result2);
    }
}
