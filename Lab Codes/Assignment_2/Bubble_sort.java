import java.util.Scanner;
import java.util.Arrays;

public class Bubble_sort {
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

        int comparision = 0;
        int swaps = 0;

        for(int i=0;i<n-1;i++){
            for(int j=0;j<n-i-1;j++){
                comparision++;
                if(arr[j] > arr[j+1]){
                    swaps++;
                    int temp = arr[j+1];
                    arr[j+1] = arr[j];
                    arr[j] = temp;
                }
            }
        }

        System.out.println("Your sorted array is: "+Arrays.toString(arr));
        System.out.println("Comparisions: "+comparision);
        System.out.println("Swaps: "+swaps);
        sc.close();

    }
}
