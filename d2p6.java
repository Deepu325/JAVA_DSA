/*
Q3. Medium – Employee Salary Management
Medium
Scenario: A company wants to calculate employee salaries after adding allowances and deducting taxes.

Problem statement:

You are given three employee basic salaries:
int[] salary = {15000, 20000, 25000};


Write a Java program that:
1. Stores the salaries in an array.
2. Calculates a 10% allowance for each employee.
3. Calculates a 5% tax on the basic salary.
4. Calculates the final salary using:
\[
\text{Final Salary} = \text{Basic Salary} + \text{Allowance} - \text{Tax}
\]

5. Displays the final salary of all three employees.
6. Calculates the total salary expenditure.
Expected output:
===== EMPLOYEE SALARY REPORT =====

Employee 1
Basic Salary: 15000
Allowance: 1500
Tax: 750
Final Salary: 15750

Employee 2
Basic Salary: 20000
Allowance: 2000
Tax: 1000
Final Salary: 21000

Employee 3
Basic Salary: 25000
Allowance: 2500
Tax: 1250
Final Salary: 26250

Total Salary Expenditure: 63000


What this tests:
- Arrays.
- Arithmetic operators.
- Percentage calculations.
- Type conversion and casting.
- Breaking a calculation into smaller steps.
*/

public class d2p6 {
    public static void main(String[] args) {
      int[] salary = {15000, 20000, 25000};

      System.out.println("===== EMPLOYEE SALARY REPORT =====");

      System.out.println("Employee 1");
      System.out.println("Basic Salary: " + salary[0]);
      System.out.println("Allowance: " + (salary[0] * 0.10));
      System.out.println("Tax: " + (salary[0] * 0.05));

    System.out.println("Final Salary\n: " + (salary[0] + (salary[0] * 0.10) - (salary[0] * 0.05)));   
        System.out.println();

      System.out.println("Employee 2");
      System.out.println("Basic Salary: " + salary[1]);
      System.out.println("Allowance: " + (salary[1] * 0.10));
      System.out.println("Tax: " + (salary[1] * 0.05));

    System.out.println("Final Salary\n: " + (salary[1] + (salary[1] * 0.10) - (salary[1] * 0.05)));   
System.out.println();
      System.out.println("Employee 3");
      System.out.println("Basic Salary: " + salary[2]);
      System.out.println("Allowance: " + (salary[2] * 0.10));
      System.out.println("Tax: " + (salary[2] * 0.05));
System.out.println();
    System.out.println("Final Salary\n: " + (salary[2] + (salary[2] * 0.10) - (salary[2] * 0.05)));   

        int totalExpenditure = (int)(salary[0] + (salary[0] * 0.10) - (salary[0] * 0.05) +
                                     salary[1] + (salary[1] * 0.10) - (salary[1] * 0.05) +
                                     salary[2] + (salary[2] * 0.10) - (salary[2] * 0.05));
    
        System.out.println("Total Salary Expenditure: " + totalExpenditure);

        
    }   
}
