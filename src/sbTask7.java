import java.util.Scanner;

public class sbTask7 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter sentence: ");
        StringBuilder sentence = new StringBuilder(scanner.nextLine());
        for (int i = 0; i < sentence.length(); i++) {
            if (sentence.charAt(i) == ' ') {
                sentence.deleteCharAt(i);
                i--;
            }
        }
        System.out.println("Result: " + sentence);
    }
}
