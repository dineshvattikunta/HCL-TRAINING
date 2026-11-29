
import java.util.*;
import java.util.function.*;

public class OrderManagement {
    public static void main(String[] args) {

        String conname = "Raghuveer";
        double price = 9000;
        int age = 90;

        Predicate<Integer> eligible = a -> a >= 18;

        Function<Double, Double> discount = p -> p - (p * 0.10);

        Consumer<String> confirm = name -> System.out.println("order placed by " + name);

        Supplier<Integer> orderId = () -> new Random().nextInt(9000) + 1000;

        if (eligible.test(age)) {
            double finalprice = discount.apply(price);

            confirm.accept(conname);

            System.out.println("orderid " + orderId.get());

            System.out.println("Final price: " + finalprice);

            Consumer<String> print = System.out::println;

            print.accept("Thank you for shopping");
        }
    }
}
