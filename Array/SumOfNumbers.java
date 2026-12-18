package Array;

import java.util.*;

public class SumOfNumbers{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] arr = new int[5];
        int sum = 0;

        System.out.print("Enter the numbers: ");
        for(int i=0; i<arr.length; i++){
            arr[i] = sc.nextInt();
            sum = sum + arr[i];
        }

        System.out.print("Total: " + sum);

        sc.close();
    }
}