import java.util.Scanner;

public class sbTask6 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter n: ");
        int n = scanner.nextInt();
        StringBuilder result = new StringBuilder();
        if (n < 1) {
            System.out.println("Invalid number.");
        } else {
            for (int i = 1; i <= n; i++) {
                result.append(i);
                if (i != n)
                    result.append(", ");
            }
            System.out.println("Result: " + result);
        }
    }
}
