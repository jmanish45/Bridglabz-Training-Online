import java.util.Scanner;

class FriendsCompare {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Amar's age and height: ");
        int amarAge = sc.nextInt();
        double amarHt = sc.nextDouble();
        System.out.print("Enter Akbar's age and height: ");
        int akbarAge = sc.nextInt();
        double akbarHt = sc.nextDouble();
        System.out.print("Enter Anthony's age and height: ");
        int anthonyAge = sc.nextInt();
        double anthonyHt = sc.nextDouble();

        String youngest = "Amar";
        int minAge = amarAge;
        if (akbarAge < minAge) { minAge = akbarAge; youngest = "Akbar"; }
        if (anthonyAge < minAge) { minAge = anthonyAge; youngest = "Anthony"; }

        String tallest = "Amar";
        double maxHt = amarHt;
        if (akbarHt > maxHt) { maxHt = akbarHt; tallest = "Akbar"; }
        if (anthonyHt > maxHt) { maxHt = anthonyHt; tallest = "Anthony"; }

        System.out.println("Youngest friend: " + youngest + " (Age: " + minAge + ")");
        System.out.println("Tallest friend: " + tallest + " (Height: " + maxHt + ")");
        sc.close();
    }
}
