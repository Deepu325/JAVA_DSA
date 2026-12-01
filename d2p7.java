/*
Q4. Hard – College Examination Result Processor
Hard
Scenario: A college wants a basic result-processing program to calculate students' marks and percentages.

Problem statement:

You are given marks for three subjects of a student:
double[] marks = {78.5, 85.5, 92.0};


Write a Java program that:
1. Stores the marks in an array.
2. Calculates the total marks.
3. Calculates the average marks.
4. Converts the average into an integer using explicit type casting.
5. Calculates the percentage assuming each subject is out of 100.
6. Displays the result in a formatted report.
7. Calculates the remaining marks needed to reach an overall total of 270.
Expected output:
===== EXAMINATION RESULT =====

Subject 1: 78.5
Subject 2: 85.5
Subject 3: 92.0

Total Marks: 256.0
Average Marks: 85.33
Integer Average: 85
Percentage: 85.33%
Marks Needed for 270: 14.0

==============================


What this tests:
- Array manipulation.
- Arithmetic operators.
- Explicit type casting.
- Floating-point calculations.
- Combining multiple concepts into one problem.
Constraint: Do not use loops, conditional statements, or advanced array methods unless you've already learned them.
*/

public class d2p7 {
    public static void main(String[] args) {
        double[] marks = {78.5, 85.5, 92.0};

        // Calculate total marks
        double totalMarks = marks[0] + marks[1] + marks[2];
        double averageMarks = totalMarks / marks.length;
        int integerAverage = (int) averageMarks;
        double percentage = (totalMarks / 300) * 100;
        double submarks1 = marks[0]/100*100 ;
        double submarks2 = marks[1]/100*100 ;
        double submarks3 = marks[2]/100*100 ;

        System.out.println("===== EXAMINATION RESULT =====");
        System.out.println("Subject 1: " + marks[0]);
        System.out.println("Subject 2: " + marks[1]);
        System.out.println("Subject 3: " + marks[2]);

        System.out.println("\nTotal Marks: " + totalMarks);
        System.out.printf("Average Marks: %.2f\n", averageMarks);
        System.out.println("Integer Average: " + integerAverage);
        System.out.printf("Percentage: %.2f%%\n", percentage);
        double marksNeeded = 270 - totalMarks;
        System.out.println("Marks Needed for 270: " + marksNeeded);

        System.out.println("\n percentage assuming each subject");
        System.out.printf("Subject 1: %.2f%%\n", submarks1);
        System.out.printf("Subject 2: %.2f%%\n", submarks2);
        System.out.printf("Subject 3: %.2f%%\n", submarks3);
        System.out.println("\n==============================");






    }
    
}
