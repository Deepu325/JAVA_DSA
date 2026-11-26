/*3. Medium – College Email Formatter
Medium
Scenario: Your college has generated email IDs, but some contain incorrect domain names.

Problem:

You receive this email:
String email = "deepu@gmail.com";


Your task is to:
1. Replace gmail.com with dscasc.edu.in.
2. Extract only the username (the portion before @).
3. Calculate the length of the username.
4. Generate a final college email display using concatenation.
Expected output:
Original Email: deepu@gmail.com
College Email: deepu@dscasc.edu.in
Username: deepu
Username Length: 5
Final Display: Welcome Deepu to DSCASC


What this tests: replace(), substring(), length() and concat().
 */

public class d1p3 {
    public static void main(String[] args)
    {
        String email = "deepu@gmail.com";
        String collegeEmail = email.replace("gmail.com", "dscasc.edu.in");
        String username = email.substring(0, email.indexOf("@"));   
        System.out.println("Original Email: " + email);
        System.out.println("College Email: " + collegeEmail);
        System.out.println("Username: " + username);
        System.out.println("Username Length: " + username.length());
        System.out.println("Final Display: Welcome " + username + " to DSCASC");

        
}
}
