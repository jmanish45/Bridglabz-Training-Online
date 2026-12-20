package Question_1;

public class one {
    public static void main(String[] args) {
        int[] units = {180, 220, 195, 310, 275, 200};
        int n = units.length;
        int sum = 0;
        int peak = 1;
        int maxi = units[0];
        int count = 0;

        for (int i = 0; i < n; i++) {
            sum += units[i];
            if (units[i] > maxi) {
                maxi = units[i];
                peak = i + 1;
            }
        }

        double average = (double) sum / n;

        for (int i = 0; i < n; i++) {
            if (units[i] > average) {
                count++;
            }
        }

        System.out.println("Average : " + average);
        System.out.println("Maximum Unit : " + maxi);
        System.out.println("Peak Month : " + peak);
        System.out.println("Above-Average : " + count);
    }
}