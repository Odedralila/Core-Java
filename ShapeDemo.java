abstract class Shape {
    abstract double area();
}

class Triangle extends Shape {
    double area() {
        return 0.5 * 10 * 6;
    }
}

class Rectangle extends Shape {
    double area() {
        return 10 * 5;
    }
}

class Circle extends Shape {
    double area() {
        return 3.14 * 5 * 5;
    }
}

public class ShapeDemo {
    public static void main(String[] args) {
        Shape t = new Triangle();
        Shape r = new Rectangle();
        Shape c = new Circle();

        System.out.println("Triangle area: " + t.area());
        System.out.println("Rectangle area: " + r.area());
        System.out.println("Circle area: " + c.area());
    }
}