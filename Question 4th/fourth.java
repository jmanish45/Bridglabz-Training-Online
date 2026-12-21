import java.util.HashMap;

public class fourth {
    public static void main(String[] args) {
        int[] tags = {3, 1, 3, 2, 1, 3, 4};
        int n = tags.length;
        HashMap<Integer, Integer> mp = new HashMap<>();
        for(int i = 0; i < n; i++) {
            mp.put(tags[i], mp.getOrDefault(tags[i], 0) + 1);
        }
        for(int i = 0; i < n; i++) {
            if(mp.get(tags[i]) > 0) {
                System.out.println(tags[i] + " : "
                    + mp.get(tags[i]));
                mp.put(tags[i], 0);
            }
        }
    }
}