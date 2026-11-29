import java.util.Scanner;

public class Powerofvalue {
        public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // Taking inputs
        System.out.print("Input x: ");
        int x = scanner.nextInt();

        System.out.print("Input n: ");
        int n = scanner.nextInt();

        long result = 1;

        // Multiplying x by itself n times
        for (int i = 1; i <= n; i++) {
            result *= x;
        }

        System.out.println("Output: " + result);
        
        scanner.close();
    }
}
