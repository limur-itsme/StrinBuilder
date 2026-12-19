import java.util.Scanner;

public class sbTask6 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter n: ");
        int n = scanner.nextInt();
        StringBuilder sb5 = new StringBuilder();
        if (n < 1) {
            System.out.println("Invalid number!");
        } else {
            for (int i = 1; i <= n; i++) {
                sb5.append(i);
                if (i != n)
                    sb5.append(", ");
            }
            System.out.println(sb5);
        }
    }
}
