import java.util.Scanner;

public class sbTask9 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        StringBuilder sb = new StringBuilder("Hello");
        int choice = 0;

        while (choice != 6) {
            System.out.println("===== TEXT EDITOR =====");
            System.out.println("1. Append text");
            System.out.println("2. Insert text");
            System.out.println("3. Delete character");
            System.out.println("4. Reverse text");
            System.out.println("5. Show text");
            System.out.println("6. Exit");
            System.out.print("Choose option: ");
            choice = scanner.nextInt();
            scanner.nextLine();

            if (choice == 1) {
                System.out.print("Enter text to append: ");
                String text = scanner.nextLine();
                sb.append(text);
                System.out.println("Updated text: " + sb);
            } else if (choice == 2) {
                System.out.print("Enter position: ");
                int pos = scanner.nextInt();
                scanner.nextLine();
                if (pos >= 0 && pos <= sb.length()) {
                    System.out.print("Enter text to insert: ");
                    String text = scanner.nextLine();
                    sb.insert(pos, text);
                    System.out.println("Updated text: " + sb);
                } else {
                    System.out.println("Invalid index!");
                }
            } else if (choice == 3) {
                System.out.print("Enter index to delete: ");
                int index = scanner.nextInt();
                scanner.nextLine();
                if (index >= 0 && index < sb.length()) {
                    sb.deleteCharAt(index);
                    System.out.println("Updated text: " + sb);
                } else {
                    System.out.println("Invalid index!");
                }
            } else if (choice == 4) {
                sb.reverse();
                System.out.println("Updated text: " + sb);
            } else if (choice == 5) {
                System.out.println("Current text: " + sb);
            } else if (choice == 6) {
                System.out.println("Exiting...");
            } else {
                System.out.println("Invalid choice!");
            }
        }
    }
}
