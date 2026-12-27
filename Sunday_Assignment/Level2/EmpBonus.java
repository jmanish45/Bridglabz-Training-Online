import java.util.Scanner;

// Calculates Zara employee bonuses and total salary payouts
class EmployeeBonus {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int count = 10;
        double highRate = 0.05;
        double lowRate = 0.02;
        int minYearsForHigh = 5;

        double[] salary = new double[count];
        double[] years = new double[count];
        double[] bonus = new double[count];
        double[] newSalary = new double[count];

        double totalBonus = 0.0;
        double totalOld = 0.0;
        double totalNew = 0.0;

        // Read and validate salary and years of service
        for (int i = 0; i < salary.length; i++) {
            System.out.println("Employee " + (i + 1) + ":");
            System.out.print("Salary: ");
            double s = sc.nextDouble();
            System.out.print("Years of service: ");
            double y = sc.nextDouble();

            if (s <= 0 || y < 0) {
                System.err.println("Invalid input. Enter salary > 0 and years >= 0.");
                i--;
                continue;
            }
            salary[i] = s;
            years[i] = y;
        }

        // Compute bonus, new salary, and totals
        for (int i = 0; i < salary.length; i++) {
            double rate = (years[i] > minYearsForHigh) ? highRate : lowRate;
            bonus[i] = salary[i] * rate;
            newSalary[i] = salary[i] + bonus[i];
            totalBonus += bonus[i];
            totalOld += salary[i];
            totalNew += newSalary[i];
        }

        System.out.println("\nTotal Old Salary: " + totalOld);
        System.out.println("Total Bonus Payout: " + totalBonus);
        System.out.println("Total New Salary: " + totalNew);
        sc.close();
    }
}
