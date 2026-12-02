

class Solution {

    int[][] rects;
    int[] prefixSum;
    int total;
    java.util.Random random;

    public Solution(int[][] rects) {
        this.rects = rects;
        this.random = new java.util.Random();

        int n = rects.length;
        prefixSum = new int[n];

        total = 0;

        for (int i = 0; i < n; i++) {

            int x1 = rects[i][0];
            int y1 = rects[i][1];
            int x2 = rects[i][2];
            int y2 = rects[i][3];

            // Calculate number of integer points
            int points = (x2 - x1 + 1) * (y2 - y1 + 1);

            total += points;
            prefixSum[i] = total;
        }
    }

    public int[] pick() {

        // Generate a random number from 1 to total
        int target = random.nextInt(total) + 1;

        // Find the rectangle using binary search
        int left = 0;
        int right = prefixSum.length - 1;

        while (left < right) {

            int mid = left + (right - left) / 2;

            if (prefixSum[mid] < target) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }

        // Select the rectangle
        int[] rect = rects[left];

        int x1 = rect[0];
        int y1 = rect[1];
        int x2 = rect[2];
        int y2 = rect[3];

        // Generate random integer coordinates
        int x = x1 + random.nextInt(x2 - x1 + 1);
        int y = y1 + random.nextInt(y2 - y1 + 1);

        return new int[]{x, y};
    }
}


/**
 * Your Solution object will be instantiated and called as such:
 * Solution obj = new Solution(rects);
 * int[] param_1 = obj.pick();
 */