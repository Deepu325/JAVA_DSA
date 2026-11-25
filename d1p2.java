/*2. Easy – Username Analyzer
Easy
Scenario: A website needs to analyze a username during registration.

Problem:

Given a username, write a Java program that displays:
1. Complete username.
2. Total number of characters.
3. First character.
4. Last character.
5. First three characters.
Sample input:
String username = "DeepuKC";


Expected output:
Username: DeepuKC
Total Characters: 7
First Character: D
Last Character: C
First Three Characters: Dee


What this tests: length(), charAt() and substring().*/

class d1p2{
    public static void main(String[] args){
        String name = "Deepu KC";

        System.out.println("Username: " +name);
        System.out.println(" Total Characters: " +name.length());
        System.out.println("first char: " +name.charAt(0));
        System.out.println("last char " +name.charAt(7));
        System.out.println("first three char: " +name.substring(0,3));
    }

}