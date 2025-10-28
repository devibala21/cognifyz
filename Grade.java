import java.util.Scanner;
public class Grade{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of grades: ");
        int count = sc.nextInt();

        // Array to store the grades
        int[] grades = new int[count];
        int sum = 0;

        // Input grades and calculate sum
        for (int i = 0; i < count; i++) {
            System.out.print("Enter grade " + (i + 1) + ": ");
            grades[i] = sc.nextInt();
            sum += grades[i];
        }
        double average = (double) sum / count;
        System.out.println("Average grade: " + average);
        sc.close();
    }
}
