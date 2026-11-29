import java.util.*;

class Student {
    int marks;
    String name;

    Student(String name, int marks) {
        this.name = name;
        this.marks = marks;
    }

    public String toString() {
        return name + " - " + marks;
    }
}

public class GenericSortingDemo {
    public static void main(String[] args) {
        List<Integer> numbers = new ArrayList<>(
            Arrays.asList(30, 10, 20)
        );

        Collections.sort(numbers);
        System.out.println("Natural order: " + numbers);

        Collections.sort(numbers, Collections.reverseOrder());
        System.out.println("Reverse order: " + numbers);

        List<Student> students = new ArrayList<>();
        students.add(new Student("Ravi", 70));
        students.add(new Student("Amit", 90));
        students.add(new Student("Kiran", 80));

        students.sort(Comparator.comparingInt(s -> s.marks));
        System.out.println("Students by marks: " + students);
    }
}

