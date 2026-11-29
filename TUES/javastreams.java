
import java.util.*;
import java.util.stream.*;

class Employee {
    int id;
    String name;
    String department;
    double salary;

    Employee(int id, String name, String department, double salary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    public String toString() {
        return id + " " + name + " " + department + " " + salary;
    }
}

public class javastreams {
    public static void main(String[] args) {

        List<Employee> employees = Arrays.asList(
            new Employee(1, "Dinesh", "IT", 50000),
            new Employee(2, "Raghu", "HR", 30000),
            new Employee(3, "Kiran", "IT", 60000),
            new Employee(4, "Arjun", "Finance", 40000),
            new Employee(5, "Rahul", "IT", 70000)
        );

        System.out.println("All Employees:");
        employees.stream()
                 .forEach(System.out::println);

        System.out.println("\nIT Department:");
        employees.stream()
                 .filter(e -> e.department.equals("IT"))
                 .forEach(System.out::println);

        System.out.println("\nSorted by Salary:");
        employees.stream()
                 .sorted(Comparator.comparingDouble(e -> e.salary))
                 .forEach(System.out::println);

        System.out.println("\nEmployee Names:");
        employees.stream()
                 .map(e -> e.name)
                 .forEach(System.out::println);

        double total = employees.stream()
                                .mapToDouble(e -> e.salary)
                                .sum();

        System.out.println("\nTotal Salary: " + total);

        employees.stream()
                 .max(Comparator.comparingDouble(e -> e.salary))
                 .ifPresent(e -> System.out.println("Highest Salary: " + e));
    }
}
