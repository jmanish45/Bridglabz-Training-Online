package DaySix;

import java.util.Scanner;
import java.util.ArrayList;





public class spiral {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of rows: ");
        int n = sc.nextInt();

        System.out.print("Enter number of columns: ");
        int m = sc.nextInt();

        int[][] arr = new int[n][m];

        System.out.println("Enter matrix elements:");

        for(int i = 0; i < n; i++) {
            for(int j = 0; j < m; j++) {
                arr[i][j] = sc.nextInt();
            }
        }

        ArrayList<Integer> ans = new ArrayList<>();

        int top = 0;
        int bottom = n - 1;
        int left = 0;
        int right = m - 1;

        while(top <= bottom && left <= right) {

            // Left to right
            for(int i = left; i <= right; i++) {
                ans.add(arr[top][i]);
            }
            top++;

            // Top to bottom
            for(int i = top; i <= bottom; i++) {
                ans.add(arr[i][right]);
            }
            right--;

            // Right to left
            if(top <= bottom) {
                for(int i = right; i >= left; i--) {
                    ans.add(arr[bottom][i]);
                }
                bottom--;
            }

            // Bottom to top
            if(left <= right) {
                for(int i = bottom; i >= top; i--) {
                    ans.add(arr[i][left]);
                }
                left++;
            }
        }

        System.out.println("Spiral Order: " + ans);

        sc.close();
    }
}