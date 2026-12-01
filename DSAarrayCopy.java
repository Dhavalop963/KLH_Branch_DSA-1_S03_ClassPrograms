import java.util.Scanner;
public class DSAarrayCopy{
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size: ");
        int a = sc.nextInt();
        int array[] = new int[a];
        int coppiedArray[] = new int[a];
        for (int i = 0; i < a; i++){
            System.out.print("Enter element " + (i + 1) + ": ");
            array[i] = sc.nextInt();
        }
        for (int j=0; j<a; j++){
            coppiedArray[j] = array[j];
        }
        System.out.println("Original array: ");
        for (int k=0; k<a; k++){
            System.out.print(array[k] + " ");
        }
        System.out.println();
        System.out.println("Copied array: ");
        for (int k=0; k<a; k++){
            System.out.print(coppiedArray[k] + " ");
        }
        
    

    }
}