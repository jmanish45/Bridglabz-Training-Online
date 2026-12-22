package Question_day3;

import java.util.Scanner;

public class nextDate {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter day: ");
        int day = sc.nextInt();

        System.out.print("Enter month: ");
        int month = sc.nextInt();

        System.out.print("Enter year: ");
        int year = sc.nextInt();

        int maxDays;

        boolean leapYear = (year % 4 == 0 && year % 100 != 0)
                           || (year % 400 == 0);

        if(month == 2) {
            if(leapYear) {
                maxDays = 29;
            }
            else {
                maxDays = 28;
            }
        }
        else if(month == 4 || month == 6 || month == 9 || month == 11) {
            maxDays = 30;
        }
        else {
            maxDays = 31;
        }

        day++;

        if(day > maxDays) {
            day = 1;
            month++;
        }

        if(month > 12) {
            month = 1;
            year++;
        }

        System.out.printf("Next Date: %02d-%02d-%04d%n", day, month, year);

        sc.close();
    }
}
