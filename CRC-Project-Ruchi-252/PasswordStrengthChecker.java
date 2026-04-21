import java.util.Scanner;

public class PasswordStrengthChecker {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your password: ");
        String password = sc.nextLine();

        checkPassword(password);
    }

    public static void checkPassword(String password) {

        boolean hasUpper = false;
        boolean hasLower = false;
        boolean hasDigit = false;
        boolean hasSymbol = false;

        // Loop through each character
        for (int i = 0; i < password.length(); i++) {
            char ch = password.charAt(i);

            if (Character.isUpperCase(ch)) {
                hasUpper = true;
            } else if (Character.isLowerCase(ch)) {
                hasLower = true;
            } else if (Character.isDigit(ch)) {
                hasDigit = true;
            } else {
                hasSymbol = true;
            }
        }

        // Strength logic
        int score = 0;

        if (hasUpper) score++;
        if (hasLower) score++;
        if (hasDigit) score++;
        if (hasSymbol) score++;

        // Output result
        if (score == 4 && password.length() >= 8) {
            System.out.println("Strong Password 💪");
        } else if (score >= 3) {
            System.out.println("Medium Password ⚠");
        } else {
            System.out.println("Weak Password ❌");
        }

        // Show details
        System.out.println("\nDetails:");
        System.out.println("Uppercase: " + hasUpper);
        System.out.println("Lowercase: " + hasLower);
        System.out.println("Digit: " + hasDigit);
        System.out.println("Symbol: " + hasSymbol);
    }
}