import java.util.Scanner;

public class FibonacciRecursion {
    static int count = 0;

    public static int fib(int n) {
        count++;

        if (n == 0)
            return 0;

        if (n == 1)
            return 1;

        return fib(n - 1) + fib(n - 2);
    }

    public static void printFibonacci(int n) {
        for (int i = 0; i < n; i++) {
            System.out.print(fib(i) + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Invalid input");
        } else {
            System.out.print("Fibonacci series: ");
            printFibonacci(n);

            count = 0;
            int value = fib(n);
            System.out.println("Fibonacci value = " + value);
            System.out.println("Function Calls = " + count);
        }

        sc.close();

        // Name: Krishanth | REG NO: 2117250020218 | CSE D
        System.out.println("NAME: KRISHANTH");
        System.out.println("REG NO: 2117250020218");
    }
}
