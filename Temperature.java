import java.util.*;
public class Temperature {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter temperature: ");
        double temp = input.nextDouble();

        System.out.print("Enter unit (C or F): ");
        char unit = input.next().charAt(0);
        if (unit == 'C') {
            double f = (temp * 9 / 5) + 32;
            System.out.println("Fahrenheit: " + f);
        } else if (unit == 'F') {
            double c = (temp - 32) * 5 / 9;
            System.out.println("Celsius: " + c);
        } else {
            System.out.println("Invalid unit.");
        }

        input.close();
    }
}
