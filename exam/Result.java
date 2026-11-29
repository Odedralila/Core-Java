package exam;

import student.Student;

public class Result {
    public static void main(String[] args) {
        Student s = new Student();
        int marks = 85;

        System.out.println("Name: " + s.name);
        System.out.println("Roll No: " + s.rollNo);
        System.out.println("Marks: " + marks);
    }
}