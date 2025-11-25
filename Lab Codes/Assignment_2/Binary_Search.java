import java.util.Scanner;
import java.util.Arrays;

public class Binary_Search {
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
        int low = 0;
        int high = n;

        while(low <= high){
            int mid = ((high+low)/2);
            if(arr[mid] == target){
                found = true;
                System.out.println("Element found at index: "+mid);
                break;
            }else if(arr[mid] > target){
                high = mid - 1;
            }else{
                low = mid + 1;
            }
        }

        if(!found){
            System.out.println("Could not find the element");
        }
        sc.close();
    }
}
