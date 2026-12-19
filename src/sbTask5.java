import java.util.Scanner;

public class sbTask5 {
    public static void main(String[] args) {
        System.out.print("Enter word: ");
        Scanner scanner = new Scanner(System.in);
        StringBuilder word = new StringBuilder(scanner.nextLine());
        System.out.println("Original: " + word);
        System.out.println("Reversed: " + word.reverse());
    }
}
