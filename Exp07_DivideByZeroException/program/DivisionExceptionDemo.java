import java.util.InputMismatchException;
import java.util.Scanner;

public class DivisionExceptionDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter numerator: ");
            int a = sc.nextInt();

            System.out.print("Enter denominator: ");
            int b = sc.nextInt();

            int result = a / b;
            System.out.println("Quotient = " + result);
        } catch (ArithmeticException e) {
            System.out.println("Exception: " + e.getMessage());
        } catch (InputMismatchException e) {
            System.out.println("Invalid Input");
        } finally {
            System.out.println("Program execution completed");
        }

        sc.close();

        // Name: Krishanth | REG NO: 2117250020218 | CSE D
        System.out.println("NAME: KRISHANTH");
        System.out.println("REG NO: 2117250020218");
    }
}
