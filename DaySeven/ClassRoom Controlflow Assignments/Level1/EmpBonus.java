import java.util.Scanner;

// Calculates Zara employee bonus for service > 5 years
class EmployeeBonusSimple {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double bonusRate = 0.05;
        int minYears = 5;
        System.out.print("Enter salary: ");
        double salary = sc.nextDouble();
        System.out.print("Enter years of service: ");
        int years = sc.nextInt();
        double bonus = (years > minYears) ? salary * bonusRate : 0.0;
        System.out.println("Bonus amount: " + bonus);
        sc.close();
    }
}
