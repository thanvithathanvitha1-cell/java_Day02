import java.util.Scanner;

public class StudentResultAnalyzer {

    public static void main(String[] args) {

        // Create Scanner object
        Scanner sc = new Scanner(System.in);

        // Ask for student's name
        System.out.print("Enter student's name: ");
        String name = sc.nextLine();

        // Ask for marks
        System.out.print("Enter marks in Subject 1: ");
        int subject1 = sc.nextInt();

        System.out.print("Enter marks in Subject 2: ");
        int subject2 = sc.nextInt();

        System.out.print("Enter marks in Subject 3: ");
        int subject3 = sc.nextInt();

        // Calculate total marks
        int total = subject1 + subject2 + subject3;

        // Calculate average
        double average = (double) total / 3;

        // Check whether student passed
        boolean passed;

        if (subject1 >= 40 && subject2 >= 40 && subject3 >= 40) {
            passed = true;
        } else {
            passed = false;
        }

        // Check distinction
        boolean distinction;

        if (passed && average >= 75) {
            distinction = true;
        } else {
            distinction = false;
        }

        // Check special award
        boolean specialAward;

        if (passed && average >= 90 &&
            subject1 >= 90 && subject2 >= 90 && subject3 >= 90) {
            specialAward = true;
        } else {
            specialAward = false;
        }

        // Display final result
        System.out.println("\n========== STUDENT RESULT ==========");
        System.out.println("Student Name : " + name);
        System.out.println("Subject 1    : " + subject1);
        System.out.println("Subject 2    : " + subject2);
        System.out.println("Subject 3    : " + subject3);
        System.out.println("------------------------------------");
        System.out.println("Total Marks  : " + total);
        System.out.println("Average      : " + average);

        if (passed) {
            System.out.println("Result       : PASS");
        } else {
            System.out.println("Result       : FAIL");
        }

        if (distinction) {
            System.out.println("Distinction  : YES");
        } else {
            System.out.println("Distinction  : NO");
        }

        if (specialAward) {
            System.out.println("Special Award: YES");
        } else {
            System.out.println("Special Award: NO");
        }

        System.out.println("====================================");

        // Close Scanner
        sc.close();
    }
}