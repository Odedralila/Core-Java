class Rectangle {
    int length, width;

    Rectangle() {
        length = 5;
        width = 4;
    }

    Rectangle(int l, int w) {
        length = l;
        width = w;
    }

    int area() {
        return length * width;
    }

    void display() {
        System.out.println("Length = " + length);
        System.out.println("Width = " + width);
        System.out.println("Area = " + area());
    }
}

public class RectangleDemo {
    public static void main(String[] args) {
        Rectangle r1 = new Rectangle();
        Rectangle r2 = new Rectangle(10, 6);

        r1.display();
        r2.display();
    }
}