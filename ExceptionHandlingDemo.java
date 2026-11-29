public class ExceptionHandlingDemo {
    static void checkNumber(int n) throws Exception {
        if (n < 0) {
            throw new Exception("Negative number is not allowed");
        }
        System.out.println("Number: " + n);
    }

    public static void main(String[] args) {
        try {
            checkNumber(-5);
            int a = 10 / 0;
        } catch (ArithmeticException e) {
            System.out.println("Arithmetic error");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        } finally {
            System.out.println("Finally block executed");
        }
    }
}