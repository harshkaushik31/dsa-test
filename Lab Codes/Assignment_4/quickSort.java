import java.util.Scanner;
import java.util.Arrays;

public class quickSort {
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
        
        quickSortArr(arr,0,n-1);

        System.out.println("Sorted Array: " + Arrays.toString(arr));
        
        sc.close();
    }

    public static void quickSortArr(int [] arr, int l, int r){
        if(l < r){
            int q = partition(arr,l,r);
            quickSortArr(arr, l, q-1);
            quickSortArr(arr, q+1, r);
        }
    }

    public static int partition(int [] arr, int l, int r){
        int x = arr[r];
        int i = l - 1;
        for(int j = l; j<= r -1;j++){
            if(arr[j] <= x){
                i++;
                swap(arr, i , j);
            }
        }
        swap(arr, i+1, r);
        return i + 1;
    }
    public static void swap(int []arr, int i, int j){
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
}
