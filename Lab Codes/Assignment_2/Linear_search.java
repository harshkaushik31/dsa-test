import java.util.Scanner;
import java.util.Arrays;

public class Linear_search{
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of elements in the array: ");
        int n = sc.nextInt();
        int arr[] = new int[n];
        for(int i=0;i<n;i++){
            System.out.println("Enter the element: ");
            int element = sc.nextInt();
            arr[i] = element;
        }

        System.out.println("Your entered array is: "+Arrays.toString(arr));

        System.out.println("Enter the target: ");
        int target = sc.nextInt();

        boolean found = false;

        int comparisons = 0;
        for(int i=0;i<n;i++){
            comparisons++;
            if(arr[i] == target){
                found = true;
                System.out.println("The position is: "+i);
                System.out.println("The comparision are: "+comparisons);
            }
        }

        if(!found){
            System.out.println("Could not find the element");
        }
        
        sc.close();
    }
}