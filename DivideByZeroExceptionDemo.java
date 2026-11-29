class DivideByZeroException extends Exception {
    DivideByZeroException(String message) {
        super(message);
    }
}

public class DivideByZeroExceptionDemo {
    public static void main(String[] args) {
        int a = 10, b = 0;

        try {
            if (b == 0) {
                throw new DivideByZeroException("Cannot divide by zero");
            }
            System.out.println(a / b);
        } catch (DivideByZeroException e) {
            System.out.println(e.getMessage());
        }
    }
}