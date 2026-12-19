import java.util.Scanner;

public class sbTask7 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        System.out.print("Enter sentence: ");
        StringBuilder sb6 = new StringBuilder(scanner.nextLine());
        for (int i = 0; i < sb6.length(); i++) {
            if (sb6.charAt(i) == ' ') {
                sb6.deleteCharAt(i);
                i--;
            }
        }
        System.out.println(sb6);
    }
}
