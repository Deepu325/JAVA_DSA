/* 4. Hard – Student ID Card Generator
Hard
Scenario: Your college wants to generate a basic student ID card from a single student identification string.

Problem:

You receive the following ID:
String studentID = "MCA2026DEEPU001";


Your task is to:
1. Extract the course name.
2. Extract the admission year.
3. Extract the student's name.
4. Extract the final three-digit registration number.
5. Display the first and last characters of the original ID.
6. Calculate the total length of the ID.
7. Generate a formatted ID card using string concatenation.
Expected output:
====== STUDENT ID CARD ======
Course: MCA
Admission Year: 2026
Student Name: DEEPU
Registration Number: 001
First Character: M
Last Character: 1
Total ID Length: 15
=============================


What this tests: Combining all the learned String methods, variable management and logical indexing. */

class d1p4 {
    public static void main(String[] args) {
        String studID = "MCA2026Deepu_0016";
        int studIDlen = studID.length();

        System.out.println("====== STUDENT ID CARD ======");
        System.out.println("Course: " + studID.substring(0, 3));
        System.out.println("Admission year: " + studID.substring(3, 7));
        System.out.println("Student name: " + studID.substring(7, studID.indexOf("_")));
        System.out.println("Registration number: " + studID.substring(studID.indexOf("_") + 1));
        System.out.println("First char: " + studID.charAt(0));
        System.out.println("Last char: " + studID.charAt(studIDlen - 1));
        System.out.println("Total ID length: " + studIDlen);
    }
}