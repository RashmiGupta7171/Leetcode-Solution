
class Solution {
    int[] prefixSum;
    int totalSum;
    Random rand;

    public Solution(int[] w) {
        prefixSum = new int[w.length];
        totalSum = 0;
        rand = new Random();

        for (int i = 0; i < w.length; i++) {
            totalSum += w[i];
            prefixSum[i] = totalSum;
        }
    }

    public int pickIndex() {
        int target = rand.nextInt(totalSum) + 1;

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

        return left;
    }
}


/**
 * Your Solution object will be instantiated and called as such:
 * Solution obj = new Solution(w);
 * int param_1 = obj.pickIndex();
 */