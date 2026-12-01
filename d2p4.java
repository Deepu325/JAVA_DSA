/*
Q1. Easy – Student Marks Storage
Easy
Scenario: A teacher wants to store the marks of three students and display them.

Problem statement:

Write a Java program that:
1. Creates an integer array to store marks of three students.
2. Initializes it with marks: 85, 92, and 78.
3. Displays each student's marks using array indexing.
4. Calculates and displays the total marks.
Expected output:
===== STUDENT MARKS =====
Student 1: 85
Student 2: 92
Student 3: 78
Total Marks: 255


What this tests:
- Array declaration and initialization.
- Array indexing.
- Arithmetic operators.
Constraint: Do not use loops unless you have already learned them.
*/


public class d2p4 {
    public static void main(String[] args) {
        
    int [] s1 = {85, 92, 78};
    System.out.println("===== STUDENT MARKS =====");
    System.out.println("Student 1: " + s1[0]);
    System.out.println("Student 2: " + s1[1]);
    System.out.println("Student 3: " + s1[2]);

    int total = s1[0] + s1[1] + s1[2];
    System.out.println("Total Marks: " + total);

    }
}
