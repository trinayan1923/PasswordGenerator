import java.util.Random;
import java.util.Scanner;

public class PasswordGenerator {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        System.out.print("Enter password length: ");
        int length = sc.nextInt();

        System.out.print("Include Uppercase letters? (y/n): ");
        char upper = sc.next().charAt(0);

        System.out.print("Include Lowercase letters? (y/n): ");
        char lower = sc.next().charAt(0);

        System.out.print("Include Numbers? (y/n): ");
        char numbers = sc.next().charAt(0);

        System.out.print("Include Special Characters? (y/n): ");
        char special = sc.next().charAt(0);

        String upperChars = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        String lowerChars = "abcdefghijklmnopqrstuvwxyz";
        String numberChars = "0123456789";
        String specialChars = "!@#$%^&*()_+";

        String allChars = "";

        if (upper == 'y') allChars += upperChars;
        if (lower == 'y') allChars += lowerChars;
        if (numbers == 'y') allChars += numberChars;
        if (special == 'y') allChars += specialChars;

        if (allChars.isEmpty()) {
            System.out.println("❌ You must select at least one character type!");
            return;
        }

        StringBuilder password = new StringBuilder();

        for (int i = 0; i < length; i++) {
            int index = random.nextInt(allChars.length());
            password.append(allChars.charAt(index));
        }

        System.out.println("✅ Generated Password: " + password);
    }
}
