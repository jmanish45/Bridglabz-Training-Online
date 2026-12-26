package DaySeven;


import java.util.Scanner;

public class magic {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = 3;
        int[][] arr = new int[n][n];
        
        System.out.println("Enter 3x3 matrix:");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                arr[i][j] = sc.nextInt();
            }
        }

        int check = 0;

        for (int j = 0; j < 3; j++) {
            check = check + arr[0][j];
        }

        boolean isMagic = true;

        for (int i = 0; i < 3; i++) {
            int sum = 0;
            for (int j = 0; j < 3; j++) {
                sum = sum + arr[i][j];
            }
            if (sum != check) {
                isMagic = false;
                break;
            }
        }

        if (isMagic) {
            for (int j = 0; j < 3; j++) {
                int sum = 0;
                for (int i = 0; i < 3; i++) {
                    sum = sum + arr[i][j];
                }
                if (sum != check) {
                    isMagic = false;
                    break;
                }
            }
        }

        if (isMagic) {
            int diag = 0;
            int diag2 = 0;
            for (int i = 0; i < 3; i++) {
                diag = diag + arr[i][i];
                diag2 = diag2 + arr[i][n-1- i];
            }

            if (diag != check || diag2 != check) {
                isMagic = false;
            }
        }

        if (isMagic) {
            System.out.println("Magic Square : Yes (Target Sum: " + check + ")");
        } else {
            System.out.println("Not Magic");
        }

        sc.close();
    }
}

//8 1 6 3 5 7 4 9 2