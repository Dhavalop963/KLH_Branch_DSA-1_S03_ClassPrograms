import java.util.Scanner;
public class DSAarraySumOfTwo{
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size: ");
        int a = sc.nextInt();
        int nums[] = new int[a];
        int count = 0;
        for (int i = 0; i < a; i++){
            System.out.print("Enter element " + (i + 1) + ": ");
            nums[i] = sc.nextInt();
        }
        System.out.print("Enter target sum: ");
        int target = sc.nextInt();
        for (int j = 0; j < a; j++){
            for (int k = j+1; k < a; k++){
                if (nums[j] + nums[k] == target){
                    System.out.println("indices: " + "["+j+","+k+"]");
                    count++;
                }
                
            }
        
        }
        if (count == 0){
            System.out.println("No indices sum up to target");
        }

    

    }
}