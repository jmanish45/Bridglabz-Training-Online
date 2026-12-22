package DayFour;



import java.util.Scanner;
import java.util.Arrays;

public class rotate {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter array size: ");
        int n = sc.nextInt();
        int[] arr = new int[n];

        System.out.println("Enter array elements:");
        for(int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.print("Enter K: ");
        int k = sc.nextInt();

        k = k % n;

        int[] temp = new int[k];
        
        for(int i = 0; i < k; i++) {
            temp[i] = arr[i];
        }

        for(int i = k; i < n; i++) {
            arr[i - k] = arr[i];
        }
        for(int i = 0; i < k; i++) {
            arr[n - k + i] = temp[i];
        }
        System.out.println("Rotated Array: " + Arrays.toString(arr));
        sc.close();
    }
}