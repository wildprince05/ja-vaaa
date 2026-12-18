import java.util.*;

public class MiddleElement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size: ");
        int size = sc.nextInt();

        int[] arr = new int[size];

        System.out.print("Enter numbers: ");
        for (int i = 0; i < size; i++) {
            arr[i] = sc.nextInt();
        }

        if (size % 2 == 1) {
            System.out.println("Middle: " + arr[size / 2]);
        } else {
            System.out.println("Middles: " + arr[size / 2 - 1] + " and " + arr[size / 2]);
        }

        sc.close();
    }
}