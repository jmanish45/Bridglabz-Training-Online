package DayFive;

import java.util.Scanner;

public class access {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter permission code: ");
        int code = sc.nextInt();

        if(code < 0 || code > 7) {
            System.out.println("Invalid  code");
            return;
        }

        String view = "No";
        String edit = "No";
        String delete = "No";

        if((code & 1) != 0) {
            view = "Yes";
        }

        if((code & 2) != 0) {
            edit = "Yes";
        }

        if((code & 4) != 0) {
            delete = "Yes";
        }

        System.out.println("Code " + code + " -> View: " + view
                + " | Edit: " + edit + " | Delete: " + delete);

        sc.close();
    }
}