import java.util.Scanner;

// Checks whether a person is eligible to vote
class VoteCheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int minAge = 18;
        System.out.print("Enter age: ");
        int age = sc.nextInt();
        if (age >= minAge) {
            System.out.println("The person's age is " + age + " and can vote.");
        } else {
            System.out.println("The person's age is " + age + " and cannot vote.");
        }
        sc.close();
    }
}
