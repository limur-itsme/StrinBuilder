import java.util.Scanner;

public class sbTask8 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter text containing letters and digits: ");
        StringBuilder text = new StringBuilder(scanner.nextLine());
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            if (Character.isDigit(ch)) {
                text.setCharAt(i, '*');
            }
        }
        System.out.println("Result: " + text);
    }
}
