import java.util.Scanner;

public class sbTask8 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter text containing letters and digits: ");
        StringBuilder sb6 = new StringBuilder(scanner.nextLine());
        for (int i = 0; i < sb6.length(); i++) {
            char ch = sb6.charAt(i);
            if (Character.isDigit(ch)) {
                sb6.setCharAt(i, '*');
            }
        }
        System.out.println(sb6);
    }
}
