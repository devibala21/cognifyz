import java.io.*;
import java.util.Scanner;

public class fileEncryptDecrypt {
    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter 'e' to encrypt or 'd' to decrypt: ");
        char choice = sc.next().charAt(0);
        sc.nextLine(); // consume newline

        System.out.print("Enter file path: ");
        String inputPath = sc.nextLine();

        System.out.print("Enter output file path: ");
        String outputPath = sc.nextLine();

        System.out.print("Enter key (number): ");
        int key = sc.nextInt();
        if (choice == 'd') key = -key; // reverse shift for decryption

        BufferedReader reader = new BufferedReader(new FileReader(inputPath));
        BufferedWriter writer = new BufferedWriter(new FileWriter(outputPath));
        int ch;

        while ((ch = reader.read()) != -1) {
            writer.write(ch + key); // simple character shift
        }

        reader.close();
        writer.close();
        System.out.println("Operation completed.");
        sc.close();
    }
}

