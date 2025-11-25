import java.io.*;
import java.util.*;
import java.text.*;
import java.math.*;
import java.util.regex.*;

public class Solution {

    public static void main(String[] args) {
        /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Solution. */
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        String rollNo = sc.next();
        int [] left = new int[n];
        int [] right = new int[n];
        for(int i = 1; i < n+1; i++){
            left[i-1] = rollNo.charAt(i) - '0';
        }
        for (int i = 1; i < n+1; i++) {
            right[i-1] = rollNo.charAt(i + n) - '0';
        }
        Arrays.sort(left);
        Arrays.sort(right);

        boolean allLess = true;
        boolean allGreater = true;

        for(int i = 0;i<n;i++){
            if(left[i] > right[i]){
                allLess = false;
            }
        }

        for(int i = 0;i<n;i++){
            if(left[i] < right[i]){
                allGreater = false;
            }
        }

        boolean res = allLess || allGreater;

        if(res == true){
            System.out.println("UNLUCKY");
        }else{
            System.out.println("MIGHT BE LUCKY");
        }

    }
}