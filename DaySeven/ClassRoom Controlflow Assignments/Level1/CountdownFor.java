import java.util.Scanner;

// Countdown using a for loop
class CountdownFor {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter countdown start value: ");
        int start = sc.nextInt();
        for (int counter = start; counter >= 1; counter--) {
            System.out.println(counter);
        }
        sc.close();
    }
}
