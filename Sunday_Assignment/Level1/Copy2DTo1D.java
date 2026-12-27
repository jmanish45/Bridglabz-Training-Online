import java.util.Scanner;

// Class to copy a 2D matrix into a 1D array
class Copy2DTo1D {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Read and validate dimensions
        System.out.print("Enter number of rows: ");
        int rows = sc.nextInt();
        System.out.print("Enter number of columns: ");
        int cols = sc.nextInt();
        if (rows <= 0 || cols <= 0) {
            System.err.println("Invalid dimensions. Rows and columns must be positive.");
            System.exit(0);
        }

        int[][] mat = new int[rows][cols];

        // Read 2D array elements
        System.out.println("Enter elements of the " + rows + "x" + cols + " matrix:");
        for (int i = 0; i < mat.length; i++) {
            for (int j = 0; j < mat[i].length; j++) {
                mat[i][j] = sc.nextInt();
            }
        }

        // Copy 2D elements into 1D array
        int[] flat = new int[rows * cols];
        int idx = 0;
        for (int i = 0; i < mat.length; i++) {
            for (int j = 0; j < mat[i].length; j++) {
                flat[idx] = mat[i][j];
                idx++;
            }
        }

        // Display 1D array
        System.out.print("1D Array elements: ");
        for (int i = 0; i < flat.length; i++) {
            System.out.print(flat[i] + " ");
        }
        System.out.println();

        sc.close();
    }
}
