import java.util.Scanner;

public class FactorialCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter integer :");
        int num = scanner.nextInt();

        if (num < 0) {
            System.out.println("Factorial is negative.");
        } else {
            long factorial = 1;
            for (int i = 1; i <= num; i++) {

                factorial *= i;
            }
            System.out.println("Factorialof"+num+" is: "+ factorial);
        }

        scanner.close();
    }
}