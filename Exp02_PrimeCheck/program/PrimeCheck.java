import java.util.Scanner;

public class PrimeCheck {
    static boolean isPrime(int n) {
        if (n <= 1) return false;
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter N (or a range: start end): ");
            String[] parts = sc.nextLine().trim().split("\\s+");

            if (parts.length == 2) {
                int start = Integer.parseInt(parts[0]);
                int end = Integer.parseInt(parts[1]);
                System.out.print("Prime numbers between " + start + " and " + end + ":");
                for (int i = start; i <= end; i++) {
                    if (isPrime(i)) System.out.print(" " + i);
                }
                System.out.println();
            } else {
                int n = Integer.parseInt(parts[0]);
                if (isPrime(n)) {
                    System.out.println(n + " is Prime");
                } else {
                    System.out.println(n + " is Not Prime");
                }
            }
        } catch (Exception e) {
            System.out.println("Invalid input! Please enter a valid integer.");
        }

        sc.close();

        // Name: Krishanth | REG NO: 2117250020218 | CSE D
        System.out.println("NAME: KRISHANTH");
        System.out.println("REG NO: 2117250020218");
    }
}
