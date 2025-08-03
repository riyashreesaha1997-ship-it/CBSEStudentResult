import java.util.Scanner;

public class CBSEStudentResult {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

// Array to Hold Marks
    int[] marks = new int[5];
    int total = 0;

        System.out.println("Enter Marks for 5 Subjects (Out of 100):");

// Input Marks
    for (int i=0; i<5; i++) {
        System.out.print("Subject" + (i+1) + ": ");
        marks [i] = sc.nextInt();
    if (marks [i] < 0 || marks [i] > 100) {
        System.out.println("Invalid Input. Marks should be between 0 to 100");

    return;
    }
    total += marks [i];
    }

// Calculate Percentage
    double percentage = total / 5.0;

// Calculate CGPA (each subject grade point is marks/10)
    double cgpa = 0.0;
    for (int mark : marks) {
        cgpa += mark / 10.0; // Grade point for each subject
    }
    cgpa /= 5;

// Assign Grade based on percentage
    String grade;
    if (percentage >= 90) {
        grade = "A+";
    } else if (percentage >= 80) {
        grade = "A";
    } else if (percentage >= 70) {
        grade = "B+";
    } else if (percentage >= 60) {
        grade = "C";
    } else if (percentage >= 50) {
        grade = "D";
    } else {
        grade = "Fail";
    }


// Display Results
        System.out.println("\n----Student Result----");
        System.out.println("Total Marks:" + total + " /500");
        System.out.printf("Percentage: %.2f %% \n", percentage);
        System.out.printf("CGPA: %.2f \n", cgpa);
        System.out.println("Grade:" + grade);

    }
}