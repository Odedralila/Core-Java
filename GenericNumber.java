class NumberBox<T> {
    T value;

    NumberBox(T value) {
        this.value = value;
    }

    void display() {
        System.out.println("Value: " + value);
    }
}

public class GenericNumber {
    public static void main(String[] args) {
        NumberBox<Integer> n1 = new NumberBox<>(100);
        NumberBox<Float> n2 = new NumberBox<>(12.5f);

        n1.display();
        n2.display();
    }
}