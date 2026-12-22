package Question_day3;







import java.util.Scanner;




public class ninth {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter hour: ");
        int hour = sc.nextInt();
        System.out.print("Enter minute: ");
        int minute = sc.nextInt();

        double hourAngle = (hour % 12) * 30 + minute * 0.5;
        double minuteAngle = minute * 6;

        double angle = Math.abs(hourAngle - minuteAngle);

        if(angle > 180) {
            angle = 360 - angle;
        }

        System.out.println("Smaller Angle: " + angle );

        sc.close();
    }
}