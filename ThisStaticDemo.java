class Student {
    int rollNo;
    String name;
    static String college = "Silver Oak University";

    Student(int rollNo, String name) {
        this.rollNo = rollNo;
        this.name = name;
    }

    void display() {
        System.out.println(rollNo + " " + name + " " + college);
    }
}

public class ThisStaticDemo {
    public static void main(String[] args) {
        Student s1 = new Student(1, "Amit");
        Student s2 = new Student(2, "Ravi");

        s1.display();
        s2.display();
    }
}