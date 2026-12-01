import java.util.Scanner;

public class ArraySum {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the number of elements: ");
        int size = scanner.nextInt();

        int[] arr = new int[size];
        int sum = 0;

        System.out.println("Enter " + size + " elements:");
        for (int i = 0; i < size; i++) {
            arr[i] = scanner.nextInt();
            sum += arr[i];
        }

        System.out.print("\nArray elements: ");
        for (int num : arr) {
            System.out.print(num + " ");
        }
        System.out.println();

        
        System.out.println("Sum of all elements = " + sum);

        int avg= sum / size;
        System.out.println("Average of all elements = " + avg);

        scanner.close();
    }
}