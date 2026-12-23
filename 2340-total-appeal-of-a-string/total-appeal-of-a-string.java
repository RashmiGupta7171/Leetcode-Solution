
class Solution {
    public long appealSum(String s) {
        int n = s.length();
        int[] last = new int[26];

        // Initialize all positions to -1
        for (int i = 0; i < 26; i++) {
            last[i] = -1;
        }

        long result = 0;

        for (int i = 0; i < n; i++) {
            int c = s.charAt(i) - 'a';

            result += (long)(i - last[c]) * (n - i);

            last[c] = i;
        }

        return result;
    }
}
