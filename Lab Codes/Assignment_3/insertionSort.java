import java.util.Arrays;
import java.util.Scanner;

public class insertionSort {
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
        
        insertionSortArr(arr, n);

        System.out.println("Sorted array: " + Arrays.toString(arr));
        
        sc.close();
    }

    public static void insertionSortArr(int []arr ,int n){

        int comparison = 0;
        int swaps = 0;
        
        for(int i=1;i<arr.length;i++){
            int key = arr[i];
            int j = i - 1;

            while(j >= 0 && arr[j] > key){
                comparison++;
                swaps++;
                arr[j+1] = arr[j];
                j--;
            }

            swaps++;
            arr[j+1] = key;
        }

        System.out.println("The number of comparisions are: "+comparison);
        System.out.println("The number of swaps are: "+swaps);
    
    }
}
