public class third {
    public static void main(String[] args) {
        int[][] marks = {
            {80, 70, 90},
            {60, 80, 70},
            {100, 90, 80}
        };

        int n = marks.length;
        int m = marks[0].length;

        for(int i = 0; i < n; i++) {
            int sum = 0;

            for(int j = 0; j < m; j++) {
                sum += marks[i][j];
            }

            double average = (double) sum / m;

            System.out.println("Student " + (i + 1) + " Avg: " + average);
        }

        for(int j = 0; j < m; j++) {
            int sum = 0;

            for(int i = 0; i < n; i++) {
                sum += marks[i][j];
            }

            double average = (double) sum / n;

            System.out.println("Subject " + (j + 1) + " Avg: " + average);
        }
    }
}