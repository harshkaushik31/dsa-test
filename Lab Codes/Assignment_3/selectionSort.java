import java.util.Arrays;
import java.util.Scanner;

public class selectionSort {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the array: ");
        int n = sc.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.println("Enter the data: ");
            int elem = sc.nextInt();
            arr[i] = elem;
        }

        System.out.println("Original array: " + Arrays.toString(arr));
        
        selectionSortArr(arr, n);

        System.out.println("Sorted array: " + Arrays.toString(arr));
        
        sc.close();
    }

    public static void selectionSortArr(int []arr, int n){

        int comparisions = 0;
        int swaps = 0;

        for(int i=0;i<n-1;i++){
            int min_index = i;
            for(int j = i+1;j<n;j++){
                comparisions++;
                if(arr[j] < arr[min_index]){
                    min_index = j;
                }
            }
            if(i != min_index){
                swaps++;
                swap(arr, i, min_index);
            }
        }

        System.out.println("The number of comparisions are: "+comparisions);
        System.out.println("The total number of swaps are: "+swaps);
    }
    public static void swap(int []arr, int i, int j){
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
}
