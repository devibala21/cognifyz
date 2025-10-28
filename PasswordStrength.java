import java.util.Scanner;

public class PasswordStrength {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your password: ");
        String pwd = sc.nextLine();

        boolean hasUpper = false, hasLower = false, hasDigit = false, hasSpecial = false;

        for (char c : pwd.toCharArray()) {
            if (Character.isUpperCase(c)) hasUpper = true;
            else if (Character.isLowerCase(c)) hasLower = true;
            else if (Character.isDigit(c)) hasDigit = true;
            else hasSpecial = true;
        }

        if (pwd.length() >= 8 && hasUpper && hasLower && hasDigit && hasSpecial)
            System.out.println("Strong password");
        else if (pwd.length() >= 6 && ((hasUpper && hasLower) || (hasLower && hasDigit)))
            System.out.println("Medium password");
        else
            System.out.println("Weak password");
    }
}

