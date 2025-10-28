import java.util.Random;
import java.util.Scanner;

public class Password {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        String numbers = "0123456789";
        String lowercase = "abcdefghijklmnopqrstuvwxyz";
        String uppercase = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        String special = "!@#$%^&*()-_=+<>?";

        // Build the character pool
        String charPool = "";

        // Get password length
        System.out.print("Enter password length: ");
        int length = scanner.nextInt();
        scanner.nextLine();

        // Ask user for character type inclusion
        System.out.print("Include numbers? (yes/no): ");
        if (scanner.nextLine().equalsIgnoreCase("yes")) {
            charPool += numbers;
        }

        System.out.print("Include lowercase letters? (yes/no): ");
        if (scanner.nextLine().equalsIgnoreCase("yes")) {
            charPool += lowercase;
        }

        System.out.print("Include uppercase letters? (yes/no): ");
        if (scanner.nextLine().equalsIgnoreCase("yes")) {
            charPool += uppercase;
        }

        System.out.print("Include special characters? (yes/no): ");
        if (scanner.nextLine().equalsIgnoreCase("yes")) {
            charPool += special;
        }

        // Check if charPool is not empty
        if (charPool.isEmpty()) {
            System.out.println("No character types selected. Cannot generate password.");
        } else {
            StringBuilder password = new StringBuilder();

            // Generate random password
            for (int i = 0; i < length; i++) {
                int index = random.nextInt(charPool.length());
                password.append(charPool.charAt(index));
            }
            System.out.println("Generated Password: " + password.toString());
        }
    }
}
