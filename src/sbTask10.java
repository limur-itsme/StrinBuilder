import java.util.Scanner;

public class sbTask10 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String[] names = new String[3];
        int[] ages = new int[3];
        int[] grades = new int[3];
        int sum = 0;

        for (int i = 0; i < 3; i++) {
            System.out.println("Student " + (i + 1) + ":");
            System.out.print("Enter name: ");
            names[i] = scanner.nextLine();

            System.out.print("Enter age: ");
            ages[i] = scanner.nextInt();

            System.out.print("Enter grade (0-100): ");
            int grade = scanner.nextInt();
            while (grade < 0 || grade > 100) {
                System.out.print("Invalid grade! Enter grade (0-100): ");
                grade = scanner.nextInt();
            }
            scanner.nextLine();

            grades[i] = grade;
            sum += grades[i];
        }

        double average = sum / 3.0;

        StringBuilder reportBuilder = new StringBuilder();
        reportBuilder.append("===== STUDENT REPORT =====\n");
        for (int i = 0; i < 3; i++) {
            reportBuilder.append(i + 1)
                    .append(". ")
                    .append(names[i])
                    .append(" | Age: ")
                    .append(ages[i])
                    .append(" | Grade: ")
                    .append(grades[i])
                    .append("\n");
        }
        reportBuilder.append("\nAverage grade: ").append(String.format("%.2f", average));

        String report = reportBuilder.toString();
        System.out.println(report);
    }
}
