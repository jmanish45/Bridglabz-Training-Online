package Question_2;

public class two {
    public static void main(String[] args) {
        int[] readings = {-11, -15, 6, 9, 7, 11};
        int n = readings.length;
        boolean danger = false;

        for(int i = 0; i < n; i++) {
            if(readings[i] < -10) {
                System.out.println("Sensor glitch: " + readings[i]);
                continue;
            }

            if(readings[i] > 8) {
                System.out.println("Danger at Reading #" 
                    + (i + 1) + " (" + readings[i] + ")");
                danger = true;
                break;
            }
        }

        if(!danger) {
            System.out.println("All Safe");
        }
    }
}
