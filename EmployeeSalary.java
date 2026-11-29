class Employee {
    String name = "Rahul";
    String designation = "Manager";
}

class Salary extends Employee {
    int salary = 30000;

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Designation: " + designation);
        System.out.println("Salary: " + salary);
    }
}

public class EmployeeSalary {
    public static void main(String[] args) {
        Salary s = new Salary();
        s.display();
    }
}