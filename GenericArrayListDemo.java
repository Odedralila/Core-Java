import java.util.ArrayList;
import java.util.Collections;

public class GenericArrayListDemo {
    public static void main(String[] args) {
        ArrayList<String> names = new ArrayList<>();

        names.add("Ravi");
        names.add("Amit");
        names.add("Kiran");

        Collections.sort(names);

        System.out.println("Sorted names:");
        for (String name : names) {
            System.out.println(name);
        }

        ArrayList<Integer> numbers = new ArrayList<>();
        numbers.add(30);
        numbers.add(10);
        numbers.add(20);

        Collections.sort(numbers);
        System.out.println("Sorted numbers: " + numbers);
    }
}
