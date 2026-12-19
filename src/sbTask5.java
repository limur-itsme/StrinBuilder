import java.util.Scanner;

public class sbTask5 {
    public static void main(String[] args) {
        System.out.print("Enter word: ");
        Scanner scanner = new Scanner(System.in);
        StringBuilder sb4 = new StringBuilder(scanner.nextLine());
        System.out.println("Reversed: " + sb4.reverse());
    }
}
