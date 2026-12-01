import java.util.Scanner;
public class DSAarrayMerge{
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size of array 1: ");
        int a = sc.nextInt();
        int array[] = new int[a];
        System.out.print("Enter size of array 2: ");
        int b = sc.nextInt();
        int array2[] = new int[b];
        for (int i = 0; i < a; i++){
            System.out.print("Enter element " + (i + 1) + " of array 1: ");
            array[i] = sc.nextInt();
        }
        for (int j = 0; j < b; j++){
            System.out.print("Enter element " + (j + 1) + " of array 2: ");
            array2[j] = sc.nextInt();
        }
        int mergedArray[] = new int[a + b];
        for(int k = 0; k<a; k++){
            mergedArray[k] = array[k];
        }
        for(int l = 0; l<b; l++){
            mergedArray[a + l] = array2[l];
        }
        System.out.println("Merged array: ");
        for(int m = 0; m < a + b; m++){
            System.out.print(mergedArray[m] + " ");
        }
    }
}