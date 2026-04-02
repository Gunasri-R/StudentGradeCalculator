import java.util.Scanner;

public class StudentGradeCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int subjects;
        System.out.print("Enter number of subjects: ");
        subjects = sc.nextInt();

        int total = 0;

        for(int i = 1; i <= subjects; i++) {
            System.out.print("Enter marks for subject " + i + ": ");
            int marks = sc.nextInt();
            total += marks;
        }

        double average = total / (double) subjects;

        System.out.println("Total Marks: " + total);
        System.out.println("Average: " + average);

        // Grade Calculation
        if(average >= 90) {
            System.out.println("Grade: A");
        } else if(average >= 75) {
            System.out.println("Grade: B");
        } else if(average >= 50) {
            System.out.println("Grade: C");
        } else {
            System.out.println("Grade: Fail");
        }

        sc.close();
    }
}