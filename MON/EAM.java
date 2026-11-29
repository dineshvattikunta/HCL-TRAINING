
import java.util.*;
import java.util.function.*;

public class EAM {
    public static void main(String[] args) {

        List<Integer> attendance = Arrays.asList(95, 45, 80, 30, 100);

        Predicate<Integer> eligible = a -> a >= 75;

        Consumer<Integer> print = a -> System.out.println("Eligible Attendance: " + a + "%");

        attendance.forEach(a -> {
            if (eligible.test(a)) {
                print.accept(a);
            }
        });
    }
}
