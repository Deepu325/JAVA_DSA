/* Easy – Student Profile Generator
Scenario: A college needs a simple program to generate a student's profile.

Problem:

Create variables to store:
- Student name
- College name
- Course
- Age
Generate the following output using string concatenation.

Sample input (values):
String name = "Deepu";
String college = "DSCASC";
String course = "MCA";
int age = 22;


Expected output:
===== STUDENT PROFILE =====
Name: Deepu
College: DSCASC
Course: MCA
Age: 22
===========================


What this tests: Variables, data types, comments and concat().*/

class d1{
    public static void main( String[] args)
    {
        String name = "Deepu";
        String collge = "DSCASC";
        String course = "MCA";
        int age = 22;

        System.out.println("=========STUDENT DETAILS===========");
                System.out.println("Name: " +name);
                System.out.println("Collge: " +collge);
                System.out.println("Course: " +course);
                System.out.println("Age: " +age);
         System.out.println("===========================");

    }
}