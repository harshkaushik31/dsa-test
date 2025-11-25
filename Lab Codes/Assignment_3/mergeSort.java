import java.util.Scanner;
import java.util.Arrays;

public class mergeSort {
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

        mergeSortArr(arr, 0, n - 1);

        System.out.println("Sorted array: " + Arrays.toString(arr));
        sc.close();
    }

    public static void mergeSortArr(int[] arr, int l, int r) {
        if (l < r) {
            
            int mid = l + (r - l) / 2;

            mergeSortArr(arr, l, mid);
            mergeSortArr(arr, mid + 1, r);

            merge(arr, l, mid, r);
        }
    }

    public static void merge(int[] arr, int l, int mid, int r) {
        int n1 = mid - l + 1;
        int n2 = r - mid;

        int[] left = new int[n1];
        int[] right = new int[n2];

        
        for (int index = 0; index < n1; index++) {
            left[index] = arr[l + index];
        }

        for (int index = 0; index < n2; index++) {
            right[index] = arr[mid + 1 + index];
        }

        int i = 0;
        int j = 0;
        int k = l;

        
        while (i < n1 && j < n2) {
            if (left[i] <= right[j]) {
                arr[k] = left[i];
                i++;
            } else {
                arr[k] = right[j];
                j++;
            }
            k++;
        }

        while (i < n1) {
            arr[k] = left[i];
            i++;
            k++;
        }

        while (j < n2) {
            arr[k] = right[j];
            j++;
            k++;
        }
    }
}