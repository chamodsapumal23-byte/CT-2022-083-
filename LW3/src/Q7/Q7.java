
package Q7;

import java.util.Scanner;

public class Q7 {
    public static int countDigits(int num) {
        if (num == 0) return 1;
        num = Math.abs(num);
        int count = 0;
        while (num > 0) {
            num /= 10;
            count++;
        }
        return count;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.print("Enter an integer (negative to stop): ");
            int num = scanner.nextInt();
            if (num < 0) break;
            System.out.println("Number of digits: " + countDigits(num));
        }
        System.out.println("Program terminated.");
        scanner.close();
    }
}