import java.util.Scanner;

public class StudentGradeCalculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter student name: ");
        String name = input.nextLine();

        double total = 0;

        for (int i = 1; i <= 5; i++) {
            System.out.print("Enter mark for subject " + i + ": ");
            double mark = input.nextDouble();
            total += mark;
        }

        double average = total / 5;

        System.out.println("\nStudent Name: " + name);
        System.out.println("Average Mark: " + average);

        if (average >= 50) {
            System.out.println("Result: PASS");
        } else {
            System.out.println("Result: FAIL");
        }

        input.close();
    }
}