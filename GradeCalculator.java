import java.util.Scanner;

public class GradeCalculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter Student Name: ");
        String name = input.nextLine();

        int totalSubjects = 5;
        int[] marks = new int[totalSubjects];
        int total = 0;

        for (int i = 0; i < totalSubjects; i++) {
            System.out.print("Enter marks for Subject " + (i + 1) + " (out of 100): ");
            marks[i] = input.nextInt();

            if (marks[i] < 0 || marks[i] > 100) {
                System.out.println("Invalid mark! Enter between 0 and 100.");
                i--;
                continue;
            }

            total += marks[i];
        }

        double average = total / (double) totalSubjects;
        String grade;

        if (average >= 90) {
            grade = "A+";
        } else if (average >= 80) {
            grade = "A";
        } else if (average >= 70) {
            grade = "B";
        } else if (average >= 60) {
            grade = "C";
        } else if (average >= 50) {
            grade = "D";
        } else {
            grade = "F";
        }

        System.out.println("\n----- Grade Report -----");
        System.out.println("Student: " + name);
        System.out.println("Total Marks: " + total + "/500");
        System.out.printf("Average: %.2f%%\n", average);
        System.out.println("Grade: " + grade);

        input.close();
    }    
}