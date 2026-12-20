
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

class Solution {

    private int m, n;
    private int total;
    private Map<Integer, Integer> map;
    private Random random;

    public Solution(int m, int n) {
        this.m = m;
        this.n = n;
        this.total = m * n;

        map = new HashMap<>();
        random = new Random();
    }

    public int[] flip() {

        // Pick a random index from remaining cells
        int r = random.nextInt(total);
        total--;

        // Get mapped index if available
        int x = map.getOrDefault(r, r);

        // Replace selected index with last available index
        map.put(r, map.getOrDefault(total, total));

        // Convert 1D index into 2D coordinates
        return new int[]{x / n, x % n};
    }

    public void reset() {
        total = m * n;
        map.clear();
    }
}


/**
 * Your Solution object will be instantiated and called as such:
 * Solution obj = new Solution(m, n);
 * int[] param_1 = obj.flip();
 * obj.reset();
 */