class Student {
    final int rollNo = 101;

    void display() {
        System.out.println("Roll Number: " + rollNo);
    }
}

public class FinalKeywordDemo {
    public static void main(String[] args) {
        Student s = new Student();
        s.display();

        // s.rollNo = 102; // Error: final variable cannot be changed
    }
}