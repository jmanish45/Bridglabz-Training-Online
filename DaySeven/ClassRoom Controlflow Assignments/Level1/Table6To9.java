import java.util.Scanner;

// Prints multiplication table from 6 to 9
class TableSixToNineCF {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int start = 6;
        int end = 9;
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        for (int i = start; i <= end; i++) {
            System.out.println(num + " * " + i + " = " + (num * i));
        }
        sc.close();
    }
}
