/*
Q2. Easy – Shopping Bill Calculator
Easy
Scenario: A small shop needs a program to calculate the total shopping bill.

Problem statement:

You are given the following product prices:
double price1 = 150.50;
double price2 = 200.75;
double price3 = 99.50;


Write a Java program that:
1. Stores the three prices in an array.
2. Calculates the total bill.
3. Applies a discount of ₹50.
4. Converts the final bill into an integer using explicit type casting.
5. Displays the original bill, discounted bill, and final integer amount.
Expected output:
===== SHOPPING BILL =====
Original Bill: 450.75
Discount: 50.0
Discounted Bill: 400.75
Final Amount (Integer): 400


What this tests:
- Double arrays.
- Arithmetic operators.
- Explicit type casting.
- Data type conversion.
 */
public class d2p5 {
    public static void main(String[] args) {
        double [] price = {23,55.02,80.65};
        double fp = price[0] + price[1] + price[2];
        int fp1=(int)fp;
        System.out.println("===== SHOPPING BILL =====");
        System.out.println("Original Bill: " + fp);
        System.out.println("Discount: 50.0");
        System.out.println("Discounted Bill: " + (fp-50));  
        System.out.println("Final Amount (Integer): " + fp1);

    } 
}
