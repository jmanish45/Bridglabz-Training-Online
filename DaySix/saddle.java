package DaySix;

import java.util.Scanner;

public class saddle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter matrix size: ");
        int n = sc.nextInt();
        int[][] arr = new int[n][n];
        System.out.println("Enter matrix elements:");
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < n; j++) {
                arr[i][j] = sc.nextInt();
            }
        }

        boolean saddle = false;

        for(int i = 0; i < n; i++) {

            int min = arr[i][0];
            int col = 0;
            boolean unique = true;
            for(int j = 1; j < n; j++) {
                if(arr[i][j] < min) {
                    min = arr[i][j];
                    col = j;
                    unique = true;
                }
                else if(arr[i][j] == min) {
                    unique = false;
                }
            }

            if(!unique) {
                continue;
            }
            boolean isMax = true;
            for(int k = 0; k < n; k++) {
                if(k != i && arr[k][col] >= min) {
                    isMax = false;
                    break;
                }
            }
            if(isMax) {
                System.out.println("Saddle Point: " + min
                    + " at (Row " + (i + 1)
                    + ", Col " + (col + 1) + ")");

                saddle = true;
                break;
            }
        }

        if(!saddle) {
            System.out.println("No Saddle Point Found");
        }

        sc.close();
    }
}